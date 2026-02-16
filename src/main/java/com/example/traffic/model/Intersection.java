
package com.example.traffic.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Intersection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean paused;

    @OneToMany(mappedBy = "intersection", cascade = CascadeType.ALL)
    private List<LightState> lights;

    public Long getId() { return id; }
    public boolean isPaused() { return paused; }
    public void setPaused(boolean paused) { this.paused = paused; }
    public List<LightState> getLights() { return lights; }
    public void setLights(List<LightState> lights) { this.lights = lights; }
}
