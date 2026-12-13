package com.mcod.parkinglot;

import com.mcod.parkinglot.exception.SpotUnavailableException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SpotAdminControllerTest {

    private static final long OCCUPIED_SPOT_ID = 2L;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void updateOccupiedSpotReturnsConflict() throws Exception {
        mockMvc.perform(put("/api/v1/admin/spot/{spotId}", OCCUPIED_SPOT_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"label": "G-02", "dimension": "M", "floorId": 1, "active": true}
                                """))
                .andExpect(status().isConflict())
                .andExpect(result -> assertSpotOccupied(result.getResolvedException()));
    }

    @Test
    void deleteOccupiedSpotReturnsConflict() throws Exception {
        mockMvc.perform(delete("/api/v1/admin/spot/{spotId}", OCCUPIED_SPOT_ID))
                .andExpect(status().isConflict())
                .andExpect(result -> assertSpotOccupied(result.getResolvedException()));
    }

    private void assertSpotOccupied(Exception exception) {
        assertInstanceOf(SpotUnavailableException.class, exception);
        assertEquals("Spot is occupied: " + OCCUPIED_SPOT_ID, exception.getMessage());
    }
}
