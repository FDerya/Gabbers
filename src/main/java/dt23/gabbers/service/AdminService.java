package dt23.gabbers.service;

import dt23.gabbers.model.Admin;
import dt23.gabbers.repository.AdminRepository;
import dt23.gabbers.service.Utilities.SaltMaker;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    AdminRepository adminRepository;
    HashService hashService;

    public AdminService(AdminRepository adminRepository, HashService hashService) {
        this.adminRepository = adminRepository;
        this.hashService = hashService;
    }

    // CREATE
    public void addAdmin(Admin admin) {
        String salt = new SaltMaker().generateSalt();
        String password = hashService.hash("test", salt);
        adminRepository.addAdmin(admin, salt, password);
    }

    // READ
    // TODO check toevoegen of admin klopt
    public Optional<Admin> findAdminById(int id){
        return adminRepository.findAdminById(id);
    }

    // TODO check toevoegen of admin klopt
    public Optional<Admin> findAdminByEmail(String email){
        return adminRepository.findAdminByEmail(email);
    }

    // UPDATE
    public void updateAdmin(Admin admin) {
        adminRepository.updateAdmin(admin);
    }

    // DELETE
    public void deleteAdmin(Admin admin){
        adminRepository.deleteAdmin(admin);
    }

    // LIST
    public List<Admin> findAllAdmins(){
        return adminRepository.findAllAdmins();
    }
}


