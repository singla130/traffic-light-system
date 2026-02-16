
package com.example.traffic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TrafficLightControllerTest {

    @Autowired
    MockMvc mockMvc;

    @Test
    void conflictingGreenShouldFail() throws Exception {
        mockMvc.perform(post("/api/intersections/1/change")
                .param("direction", "EAST_WEST")
                .param("color", "GREEN"))
                .andExpect(status().is5xxServerError());
    }
}
