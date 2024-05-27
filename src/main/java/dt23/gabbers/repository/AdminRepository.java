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
    public void addAdmin(Admin admin, String hash, String salt){
        jdbcAdminDAO.addAdmin(admin, hash, salt);
    }

    // READ
    public Optional<Admin> findAdminById(int idAdmin){
        return jdbcAdminDAO.findAdminById(idAdmin);
    }
    public Optional<Admin> findAdminByEmail(String email){
        return jdbcAdminDAO.findAdminByEmail(email);
    }
    public String getSalt(String email){
        return jdbcAdminDAO.getSalt(email);
    }
    public String getHash(String email) {
        return jdbcAdminDAO.getHash(email);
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



