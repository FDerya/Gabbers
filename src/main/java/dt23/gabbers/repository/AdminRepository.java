package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcAdminDAO;
import dt23.gabbers.model.Admin;
import org.apache.juli.logging.Log;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class AdminRepository {
    private JdbcAdminDAO jdbcAdminDAO;

    public AdminRepository(JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcAdminDAO = jdbcAdminDAO;
    }
    public void addAdmin(Admin admin){
        jdbcAdminDAO.addAdmin(admin);
    }
    public Optional<Admin> findAdminById(int idAdmin){
        return jdbcAdminDAO.findAdminById(idAdmin);
    }
    public List<Admin> findAllAdmins(){
        return jdbcAdminDAO.findAllAdmins();
    }
    public void updateAdmin(Admin admin) {
            jdbcAdminDAO.updateAdmin(admin);
        }
    public Optional<Admin> findAdminByUsername(String username){
        return jdbcAdminDAO.findAdminByUsername(username);
    }
    public void deleteAdmin(Admin admin){
        jdbcAdminDAO.deleteAdmin(admin);
    }

    public String getSalt(String username){
        return jdbcAdminDAO.getSalt(username);
    }

    public String getHash(String username) {
        return jdbcAdminDAO.getHash(username);
    }

    public boolean findUsername(String username) {
        return jdbcAdminDAO.findUsername(username);
    }

    public boolean findEmail(String email) {
        return jdbcAdminDAO.findEmail(email);
    }
}
