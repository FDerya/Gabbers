package dt23.gabbers.repository;

import dt23.gabbers.DAO.JdbcAdminDAO;
import dt23.gabbers.model.Admin;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public class AdminRepository {
    private JdbcAdminDAO jdbcAdminDAO;

    public AdminRepository(JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcAdminDAO = jdbcAdminDAO;
    }

    // CREATE
    public void addAdmin(Admin admin){
        jdbcAdminDAO.addAdmin(admin);
    }

    // READ
    public Optional<Admin> findAdminById(int idAdmin){
        return jdbcAdminDAO.findAdminById(idAdmin);
    }
    public Optional<Admin> findAdminByEmail(String email){
        return jdbcAdminDAO.findAdminByEmail(email);
    }
    public boolean findEmail(String email) {
        return jdbcAdminDAO.findEmail(email);
    }
    public String getSalt(String username){
        return jdbcAdminDAO.getSalt(username);
    }
    public String getHash(String username) {
        return jdbcAdminDAO.getHash(username);
    }

    // UPDATE
    public void updateAdmin(Admin admin) {
        jdbcAdminDAO.updateAdmin(admin);
    }

    // DELETE
    public void deleteAdmin(Admin admin){
        jdbcAdminDAO.deleteAdmin(admin);
    }

    // LIST
    public List<Admin> findAllAdmins(){
        return jdbcAdminDAO.findAllAdmins();
    }

}

