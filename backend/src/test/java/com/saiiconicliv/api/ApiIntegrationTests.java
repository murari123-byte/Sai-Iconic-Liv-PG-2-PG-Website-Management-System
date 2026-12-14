package com.saiiconicliv.api;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testHealthEndpoint() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ok"))
                .andExpect(jsonPath("$.service").value("sai-iconic-liv-api"));
    }

    @Test
    void testPublicRoomsEndpoint() throws Exception {
        mockMvc.perform(get("/api/rooms"))
                .andExpect(status().isOk());
    }

    @Test
    void testCreateEnquiryValidation() throws Exception {
        // Invalid sharing sharing value (should be 2, 3, or 4)
        String enquiryJson = "{\"name\":\"John Doe\",\"phone\":\"9876543210\",\"sharing\":5,\"message\":\"Interested\"}";

        mockMvc.perform(post("/api/enquiries")
                .contentType(MediaType.APPLICATION_JSON)
                .content(enquiryJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testCreateEnquirySuccess() throws Exception {
        String enquiryJson = "{\"name\":\"John Doe\",\"phone\":\"9876543210\",\"sharing\":2,\"message\":\"Interested\"}";

        mockMvc.perform(post("/api/enquiries")
                .contentType(MediaType.APPLICATION_JSON)
                .content(enquiryJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John Doe"))
                .andExpect(jsonPath("$.sharing").value(2));
    }
}
