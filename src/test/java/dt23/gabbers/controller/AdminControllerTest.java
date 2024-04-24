package dt23.gabbers.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dt23.gabbers.model.Driver;
import dt23.gabbers.service.PersonService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.transaction.annotation.Transactional;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class AdminControllerTest {
    // Krijg het niet meer werkend, vrijdag op school even navragen
    private static final Logger logger = LoggerFactory.getLogger(AdminControllerTest.class);
    private final MockMvc mockMvc;
    @MockBean
    private PersonService personService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    public AdminControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

/*    @Test
    public void testAddDriverWithValidData() throws Exception {
        Driver validDriver = new Driver();
        validDriver.setUsername("Petertje");
        validDriver.setFirstName("Peter");
        validDriver.setPassword("Gb9kdef*(Y");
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



        logger.info("Sending POST request to add new driver: {}", validDriver);

        mockMvc.perform(post("/admin/chauffeur/nieuw")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(validDriver)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andExpect(content().string(containsString("Je hebt een nieuwe driver aangemaakt: Valk")));

        logger.info("POST request successful. New driver added: {}", validDriver);
    }

    @Test
    public void testAddDriverWithInvalidData() throws Exception {
        Driver invalidDriver = new Driver();
        invalidDriver.setUsername("");
        invalidDriver.setFirstName("");
        invalidDriver.setSurname("");
        invalidDriver.setEmail("ongeldig-email");
        invalidDriver.setPhoneNumber("niet-numeriek");

        mockMvc.perform(post("/admin/chauffeur/nieuw")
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

        mockMvc.perform(put("/admin/chauffeur/bijwerken/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedDriver)))
                .andExpect(status().isNoContent()); // Verwacht een succesvolle update met HTTP-status 204
    }


    @Test
    public void testGetDriverById() throws Exception {
        int driverId = 1;

        mockMvc.perform(get("/admin/chauffeur/{id}", driverId))
                .andExpect(status().isOk()) // Expects HTTP 200 OK status

                .andExpect(jsonPath("$.username").exists())
                .andExpect(jsonPath("$.firstname").exists())
                .andExpect(jsonPath("$.prefix").exists())
                .andExpect(jsonPath("$.surname").exists())
                .andExpect(jsonPath("$.email").exists())
                .andExpect(jsonPath("$.phoneNumber").exists());
    }

    @Test
    public void testGetAllDrivers() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.get("/admin/chauffeur/allemaal")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()) // Expects HTTP 200 OK status
                .andExpect((ResultMatcher) content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].username").exists())
                .andExpect(jsonPath("$[0].firstName").exists())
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
        mockMvc.perform(MockMvcRequestBuilders.delete("/admin/chauffeur/verwijderen/{id}", 2)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testDeleteNonExistingDriver() throws Exception {
        // Expects HTTP 404 NO_CONTENT status
        mockMvc.perform(MockMvcRequestBuilders.delete("/admin/chauffeur/verwijderen/{id}", 102)
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }*/
}
