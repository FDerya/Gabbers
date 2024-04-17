package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.repository.JdbcBusDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BusServiceTest {
    private BusService busService;
    @Mock
    private JdbcBusDAO mockBusDao;
    @BeforeEach
    void setUp(){

    }

    @Test
    void saveBus() {

    }

    @Test
    void findBusById() {

    }

    @Test
    void findAllBuses() {

    }

    @Test
    void updateBus() {
    }

    @Test
    void deleteBus() {
    }
}

