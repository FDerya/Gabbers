package dt23.gabbers.repository;

import dt23.gabbers.model.Bus;
import org.springframework.stereotype.Repository;

@Repository
public class BusRepository {

   private JdbcBusDAO jdbcBusDAO;
   private JdbcDriverDAO jdbcDriverDAO;

   public BusRepository(JdbcBusDAO jdbcBusDAO, JdbcDriverDAO jdbcDriverDAO){
       this.jdbcBusDAO = jdbcBusDAO;
       this.jdbcDriverDAO = jdbcDriverDAO;

   }
    public void saveBus(Bus bus) {
        if (bus.getDriver() != null) {
            jdbcDriverDAO.addDriver(bus.getDriver());
            jdbcBusDAO.saveBus(bus);
        }
    }
    public void updateBus (Bus bus){
       if (bus.getDriver() != null) {
                jdbcDriverDAO.updateDriver(bus.getDriver());
                  jdbcBusDAO.updateBus(bus);

        }

    }
}
