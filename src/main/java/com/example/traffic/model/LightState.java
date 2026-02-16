
package com.example.traffic.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class LightState {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Direction direction;

    @Enumerated(EnumType.STRING)
    private LightColor color;

    private LocalDateTime lastChanged;

    @ManyToOne
    private Intersection intersection;

    public Direction getDirection() { return direction; }
    public void setDirection(Direction direction) { this.direction = direction; }
    public LightColor getColor() { return color; }
    public void setColor(LightColor color) { this.color = color; }
    public void setLastChanged(LocalDateTime time) { this.lastChanged = time; }
    public void setIntersection(Intersection intersection) { this.intersection = intersection; }
}
