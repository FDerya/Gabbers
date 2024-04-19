package dt23.gabbers.service;

import dt23.gabbers.controller.DriverNotFoundException;
import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.DriverDAO;
import dt23.gabbers.repository.JdbcDriverDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
public class DriverServiceTest {

    @Mock
    private JdbcDriverDAO jdbcDriverDAO;

    @InjectMocks
    private DriverService driverService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void addDriver() {

    }


    @Test
    public void testGetDriverByIdNotFound() {
        int id = 1;
        when(jdbcDriverDAO.getDriverById(id)).thenReturn(Optional.empty());
        Optional<Driver> result = driverService.getDriverById(id);
        assertFalse(result.isPresent());
    }

    @Test
    public void testGetAllDrivers() {
        List<Driver> drivers = new ArrayList<>();
        when(jdbcDriverDAO.getAllDrivers()).thenReturn(drivers);
        List<Driver> result = driverService.getAllDrivers();
        assertEquals(drivers, result);
    }

    @Test
    public void testGetAllDriversEmptyList() {
        List<Driver> drivers = Collections.emptyList();
        when(jdbcDriverDAO.getAllDrivers()).thenReturn(drivers);
        List<Driver> result = driverService.getAllDrivers();
        assertTrue(result.isEmpty());
    }

}
