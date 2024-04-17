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
        if (checkAdmin(admin)) {
            jdbcAdminDAO.addAdmin(admin);
        }
    }
    public Optional<Admin> findAdminById(int idAdmin){
     return jdbcAdminDAO.findAdminById(idAdmin);
    }
    public List<Admin> findAllAdmins(){
        return jdbcAdminDAO.findAllAdmins();
    }
    public void updateAdmin(Admin admin) {
        if (checkAdmin(admin)) {
            jdbcAdminDAO.updateAdmin(admin);
        }
    }
    public List<Admin> findAdminByUsername(String username){
     return jdbcAdminDAO.findAdminByUsername(username);
    }
    public void deleteAdmin(Admin admin){
        jdbcAdminDAO.deleteAdmin(admin);
    }

    boolean checkAdmin(Admin admin){
        return (checkEmail(admin)&&checkUsername(admin));
    }
    private boolean checkEmail(Admin admin){
        return (admin.getEmail().matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\\\.[A-Za-z0-9-]+)*(\\\\.[A-Za-z]{2,})$"));

    }
    private boolean checkUsername(Admin admin) {
        if (admin.getUsername().matches("[a-zA-Z]{15}")) {
            return (admin.getUsername().length() <= 45);
        }return false;
    }
}
