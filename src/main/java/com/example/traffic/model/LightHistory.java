
package com.example.traffic.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class LightHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long intersectionId;

    @Enumerated(EnumType.STRING)
    private Direction direction;

    @Enumerated(EnumType.STRING)
    private LightColor color;

    private LocalDateTime timestamp;

    public void setIntersectionId(Long id) { this.intersectionId = id; }
    public void setDirection(Direction direction) { this.direction = direction; }
    public void setColor(LightColor color) { this.color = color; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
