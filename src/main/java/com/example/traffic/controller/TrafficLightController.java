
package com.example.traffic.controller;

import com.example.traffic.model.*;
import com.example.traffic.service.TrafficLightService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/intersections")
@Tag(name = "Traffic Light Controller", description="Controller to Control the light ")
public class TrafficLightController {

    private final TrafficLightService service;

    public TrafficLightController(TrafficLightService service) {
        this.service = service;
    }

    /**
     * @param id
     * @param direction
     * @param color
     */
    @PostMapping("/{id}/change")
    @Operation(summary = "Change light Color ", description = "This method will change the color of light and check it was valid or not")
    public void change(@PathVariable Long id,
                       @RequestParam Direction direction,
                       @RequestParam LightColor color) {
        service.changeLight(id, direction, color);
    }
}
