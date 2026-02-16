
package com.example.traffic.service;

import com.example.traffic.model.*;
import com.example.traffic.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.concurrent.locks.ReentrantLock;

@Service
@Transactional
public class TrafficLightService {

    private final IntersectionRepository intersectionRepo;
    private final LightHistoryRepository historyRepo;
    private final ReentrantLock lock = new ReentrantLock();

    public TrafficLightService(IntersectionRepository intersectionRepo,
                               LightHistoryRepository historyRepo) {
        this.intersectionRepo = intersectionRepo;
        this.historyRepo = historyRepo;
    }

    public void changeLight(Long id, Direction direction, LightColor color) {
        lock.lock();
        try {
            Intersection intersection = intersectionRepo.findById(id).orElseThrow();

            if (intersection.isPaused())
                throw new IllegalStateException("Intersection paused");

            validateConflicts(intersection, direction, color);

            LightState light = intersection.getLights().stream()
                    .filter(l -> l.getDirection() == direction)
                    .findFirst()
                    .orElseThrow();

            light.setColor(color);
            light.setLastChanged(LocalDateTime.now());

            LightHistory history = new LightHistory();
            history.setIntersectionId(id);
            history.setDirection(direction);
            history.setColor(color);
            history.setTimestamp(LocalDateTime.now());

            historyRepo.save(history);
        } finally {
            lock.unlock();
        }
    }

    private void validateConflicts(Intersection i, Direction d, LightColor c) {
        if (c != LightColor.GREEN) return;

        i.getLights().forEach(l -> {
            if (l.getDirection() != d && l.getColor() == LightColor.GREEN) {
                throw new IllegalStateException("Conflicting GREEN detected");
            }
        });
    }
}
