/*
package dt23.gabbers.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dt23.gabbers.model.Driver;
import dt23.gabbers.model.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class DriverControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    public void testAddDriverWithValidData() throws Exception {
        Driver validDriver = new Driver();
        validDriver.setUsername("Petertje");
        validDriver.setPassword("BJK87^68ba@");
        validDriver.setFirstName("Peter");
        validDriver.setPrefix("");
        validDriver.setSurname("Valk");
        validDriver.setEmail("Petervalk@Kpn.com");
        validDriver.setPhoneNumber("1234567890");
        validDriver.setLicense(true);
        validDriver.setAvailabilityMonday(true);
        validDriver.setAvailabilityTuesday(true);
        validDriver.setAvailabilityWednesday(false);
        validDriver.setAvailabilityThursday(false);
        validDriver.setAvailabilityFriday(true);

        mockMvc.perform(post("/chauffeur/nieuw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validDriver)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(content().string(containsString("Je hebt een nieuwe driver aangemaakt: Valk")));
    }

    @Test
    public void testAddDriverWithInvalidData() throws Exception {
        Driver invalidDriver = new Driver();
        invalidDriver.setUsername("");
        invalidDriver.setPassword("123");
        invalidDriver.setFirstName("");
        invalidDriver.setSurname("");
        invalidDriver.setEmail("ongeldig-email");
        invalidDriver.setPhoneNumber("niet-numeriek");

        mockMvc.perform(post("/chauffeur/toevoegen")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDriver)))
                .andExpect(status().isMethodNotAllowed()); // Expects HTTP 405 status for method not allowed
    }


    @Test
    public void testUpdateDriver() throws Exception {
        Driver updatedDriver = new Driver();

        updatedDriver.setIdPerson(1);
        updatedDriver.setUsername("Karel_Lok");
        updatedDriver.setEmail("Karel_lok@upc.nl");
        updatedDriver.setAvailabilityThursday(true);
        updatedDriver.setAvailabilityFriday(false);

        mockMvc.perform(put("/chauffeur/bijwerken/{idChauffeur}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDriver)))
                .andExpect(status().isNoContent()); // Verwacht een succesvolle update met HTTP-status 204
    }


    @Test
    public void testGetDriverById() throws Exception {
        int driverId = 1;

        mockMvc.perform(get("/chauffeur/{idChauffeur}", driverId))
                .andExpect(status().isOk()) // Expects HTTP 200 OK status

                .andExpect(jsonPath("$.username").exists())
                .andExpect(jsonPath("$.password").exists())
                .andExpect(jsonPath("$.firstname").exists())
                .andExpect(jsonPath("$.prefix").exists())
                .andExpect(jsonPath("$.surname").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.phoneNumber").exists());
    }

    @Test
    public void testGetAllDrivers() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/chauffeur/allemaal")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Expects HTTP 200 OK status
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].username").exists())
                .andExpect(jsonPath("$[0].firstname").exists())
                .andExpect(jsonPath("$[0].prefix").exists())
                .andExpect(jsonPath("$[0].surname").exists())
                .andExpect(jsonPath("$[0].email").exists())
                .andExpect(jsonPath("$[0].license").exists())
                .andExpect(jsonPath("$[0].availabilityMonday").exists())
                .andExpect(jsonPath("$[0].availabilityTuesday").exists())
                .andExpect(jsonPath("$[0].availabilityWednesday").exists())
                .andExpect(jsonPath("$[0].availabilityThursday").exists())
                .andExpect(jsonPath("$[0].availabilityFriday").exists());
    }

    @Test
    public void testDeleteDriver() throws Exception {
        // Expects HTTP 204 NO_CONTENT status
        mockMvc.perform(MockMvcRequestBuilders.delete("/chauffeur/verwijderen/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(MockMvcResultMatchers.status().isNoContent());
    }
}*/
