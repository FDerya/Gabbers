package dt23.gabbers.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dt23.gabbers.model.Activity;
import dt23.gabbers.service.ActivityService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ActivityController.class)
public class ActivityControllerTest {
    private final MockMvc mockMvc;

    @MockBean
    private ActivityService activityService;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    public ActivityControllerTest(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    private Activity nonExistingActivity;
    private Activity existingActivity;

    @BeforeEach
    public void init() {
        nonExistingActivity = new Activity(1, "Koken", 1, 2, "9999AB", "1", 0.0, LocalDateTime.MIN, LocalDateTime.MAX, "onderbouw", null);
        existingActivity = new Activity(2, "Bakken", 2, 2, "9999AB", "1", 11.0, LocalDateTime.MIN, LocalDateTime.MAX, "senioren", null);
    }


    // Saves new activity
    @Test
    public void putNonExistingActivity() {
    }

    // Updates existing activity
    @Test
    void putExistingActivity() {
    }

    @Test
    void getActivityByIdNonExisting() {
        Optional<Activity> activity = Optional.empty();
        Mockito.when(activityService.findActivityById(3)).thenReturn(activity);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit/3")
                .param("code", String.valueOf(3));
        try {
            mockMvc.perform(request)
                    .andExpect(status().isNotFound());
        } catch (Exception exception) {
            assert(false);
        }
    }
    @Test
    void getActivityByIdExisting() {
        Optional<Activity> activity = Optional.of(existingActivity);
        Mockito.when(activityService.findActivityById(1)).thenReturn(activity);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit/1")
                .param("code", String.valueOf(1));
        try {
            mockMvc.perform(request)
                    .andExpect(status().isOk())
                    .andExpect(MockMvcResultMatchers.jsonPath("$.activityName").value("Bakken"));
        } catch (Exception exception) {
            assert(false);
        }
    }

    @Test
    void getParticipantsInActivity() {
    }

    @Test
    void deleteActivityExistingActivity() {
    }
    @Test
    void deleteActivityNonExistingActivity() {
    }

    @Test
    void getAllNoActivitiesInDatabase() {
        List<Activity> activitieList = new ArrayList<>();
        Mockito.when(activityService.findAllActivities()).thenReturn(activitieList);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit");
        try {
            mockMvc.perform(request)
                    .andExpect(status().isOk())
                    .andExpect(MockMvcResultMatchers.jsonPath("$", hasSize(0)));
        } catch (Exception exception) {
            assert(false);
        }
    }

    @Test
    public void getAll() {
        List<Activity> activityList = new ArrayList<>();
        activityList.add(nonExistingActivity);
        activityList.add(existingActivity);
        Mockito.when(activityService.findAllActivities()).thenReturn(activityList);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit");
        try {
            mockMvc.perform(request)
                    .andExpect(status().isOk())
                    .andExpect(MockMvcResultMatchers.jsonPath("$", hasSize(2)))
                    .andExpect(MockMvcResultMatchers.jsonPath("$[0].activityName").value("Koken"))
                    .andExpect(MockMvcResultMatchers.jsonPath("$[1].activityName").value("Bakken"));

        } catch (Exception exception) {
            assert(false);
        }
    }

    @Test
    void getAllByZipcodeExistingZipcodeNotInDatabase() {
        List<Activity> activityList = new ArrayList<>();
        Mockito.when(activityService.findActivityByZipcode("5555")).thenReturn(activityList);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit/search").param("pc", "5555");
        try {
            mockMvc.perform(request)
                    .andExpect(status().isNotFound());
        } catch (Exception exception) {
            assert(false);
        }
    }
    @Test
    void getAllByZipcodeExistingZipcodeInDatabase() {
        List<Activity> activityList = new ArrayList<>();
        activityList.add(nonExistingActivity);
        Mockito.when(activityService.findActivityByZipcode("9999")).thenReturn(activityList);
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders.get("/activiteit/search").param("pc", "9999");
        try {
            mockMvc.perform(request)
                    .andExpect(status().isOk())
                    .andExpect(MockMvcResultMatchers.jsonPath("$", hasSize(1)))
                    .andExpect(MockMvcResultMatchers.jsonPath("$[0].activityName").value("Koken"));
        } catch (Exception exception) {
            assert(false);
        }
    }

}
