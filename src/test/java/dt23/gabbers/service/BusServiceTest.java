//package dt23.gabbers.service;
//
//import dt23.gabbers.DAO.JdbcBusDAO;
//import dt23.gabbers.DAO.JdbcDriverDAO;
//import dt23.gabbers.model.Bus;
//import dt23.gabbers.repository.BusRepository;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.when;
//
//@SpringBootTest
// class BusServiceTest {
//
//    private JdbcBusDAO bDao = Mockito.mock(JdbcBusDAO.class);
//    private JdbcDriverDAO dDao = Mockito.mock(JdbcDriverDAO.class);
//
//    private BusRepository busRepository = new BusRepository(bDao, dDao);
//
//    private BusService busService = new BusService(busRepository);
//
//    @Test
//    void findBusById() {
//        BusRepository busRepository = Mockito.mock(BusRepository.class);
//        BusService busService = new BusService(busRepository);
//
//        //  test data
//        String numberPlateBus = "test";
//        Bus expectedBus = new Bus("test", null, 50);
//
//        // Ik heb een Optioneel object gemaakt van de bus met de opgegeven nummerplaat
//        Optional<Bus> expected = Optional.of(expectedBus);
//
//        // zoek de bus met de opgegeven nummerplaat in het repository
//        Mockito.when(busRepository.findBusById(numberPlateBus)).thenReturn(expected);
//
//        // Act
//        Optional<Bus> actual = busService.findBusById(numberPlateBus);
//
//        // Assert
//        assertEquals(expected, actual);
//
//    }
//
//}
//
