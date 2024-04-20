package dt23.gabbers.service;

import dt23.gabbers.model.Admin;
import dt23.gabbers.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    private AdminRepository adminRepository;
    @Autowired
    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public void addAdmin(Admin admin) {
        if (checkAdmin(admin)) {
           adminRepository.addAdmin(admin);
        }
    }
    public Optional<Admin> findAdminById(int idAdmin){
     return adminRepository.findAdminById(idAdmin);
    }
    public List<Admin> findAllAdmins(){
        return adminRepository.findAllAdmins();
    }
    public void updateAdmin(Admin admin) {
        if (checkAdmin(admin)) {
            adminRepository.updateAdmin(admin);
        }
    }
    public Optional<Admin> findAdminByUsername(String username){
     return adminRepository.findAdminByUsername(username);
    }
    public void deleteAdmin(Admin admin){
        adminRepository.deleteAdmin(admin);
    }

    boolean checkAdmin(Admin admin){
        return (checkUsername(admin));
    }
    private boolean checkEmail(Admin admin) {
        if (admin.getEmail().matches("^(?=.{1,64}@)[A-Za-z0-9_-]+(\\\\.[A-Za-z0-9_-]+)*@[^-][A-Za-z0-9-]+(\\\\.[A-Za-z0-9-]+)*(\\\\.[A-Za-z]{2,3})$")) {
            System.out.println("perfect");
            return true;
        }
        return false;

    }
    private boolean checkUsername(Admin admin) {
        if (admin.getUsername().matches("[a-zA-Z]{1,45}")) {
            return (admin.getUsername().length() <= 45);
        }return false;
    }
}
