
package com.example.traffic.config;

import com.example.traffic.model.*;
import com.example.traffic.repository.IntersectionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final IntersectionRepository repo;

    public DataInitializer(IntersectionRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;

        Intersection i = new Intersection();
        i.setPaused(false);

        LightState ns = new LightState();
        ns.setDirection(Direction.NORTH_SOUTH);
        ns.setColor(LightColor.GREEN);
        ns.setIntersection(i);

        LightState ew = new LightState();
        ew.setDirection(Direction.EAST_WEST);
        ew.setColor(LightColor.RED);
        ew.setIntersection(i);

        i.setLights(List.of(ns, ew));
        repo.save(i);
    }
}
