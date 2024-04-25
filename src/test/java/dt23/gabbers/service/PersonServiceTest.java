package dt23.gabbers.service;

import dt23.gabbers.DAO.JdbcDriverDAO;
import dt23.gabbers.model.Driver;
import dt23.gabbers.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)

@SpringBootTest
class PersonServiceTest {
    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonService personService;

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
        when(personRepository.getDriverById(id)).thenReturn(Optional.empty());
        Optional<Driver> result = personService.getDriverById(id);
        assertFalse(result.isPresent());
    }

    @Test
    public void testGetAllDrivers() {
        List<Driver> drivers = new ArrayList<>();
        when(personRepository.getAllDrivers()).thenReturn(drivers);
        List<Driver> result = personService.getAllDrivers();
        assertEquals(drivers, result);
    }

    @Test
    public void testGetAllDriversEmptyList() {
        List<Driver> drivers = Collections.emptyList();
        when(personRepository.getAllDrivers()).thenReturn(drivers);
        List<Driver> result = personService.getAllDrivers();
        assertTrue(result.isEmpty());
    }

}