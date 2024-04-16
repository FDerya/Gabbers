package dt23.gabbers.service;

import dt23.gabbers.model.Admin;
import dt23.gabbers.repository.JdbcAdminDAO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    JdbcAdminDAO jdbcAdminDAO;

    public AdminService(JdbcAdminDAO jdbcAdminDAO) {
        this.jdbcAdminDAO = jdbcAdminDAO;
    }
    public void addAdmin(Admin admin) {
        jdbcAdminDAO.addAdmin(admin);
    }
    public Optional<Admin> findAdminById(int idAdmin){
     return jdbcAdminDAO.findAdminById(idAdmin);
    }
    public List<Admin> findAllAdmins(){
        return jdbcAdminDAO.findAllAdmins();
    }
    public void updateAdmin(Admin admin){
        jdbcAdminDAO.updateAdmin(admin);
    }
    public List<Admin> findAdminByUsername(String username){
     return jdbcAdminDAO.findAdminByUsername(username);
    }
    public void deleteAdmin(Admin admin){
        jdbcAdminDAO.deleteAdmin(admin);
    }
}
