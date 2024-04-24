package dt23.gabbers.service;

import dt23.gabbers.model.Admin;
import dt23.gabbers.repository.AdminRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    private AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public void addAdmin(Admin admin) {

    }

    public void updateAdmin(Admin admin) {

    }

    public Optional<Admin> findAdminById(int idPerson) {
        return adminRepository.findAdminById(idPerson);
    }

    public List<Admin> findAllAdmins() {
        return null;
    }

    public Optional<Admin> findAdminByUsername(String username) {
        return adminRepository.findAdminByUsername(username);
    }

    public void deleteAdmin(Admin admin){

    }
}
