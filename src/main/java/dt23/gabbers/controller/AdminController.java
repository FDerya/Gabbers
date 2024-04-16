package dt23.gabbers.controller;

import dt23.gabbers.model.Admin;
import dt23.gabbers.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/admin")
public class AdminController {
    private AdminService adminService;
    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }
    @PutMapping("/update/{id}")
    ResponseEntity<?> updateAdmin(@PathVariable("id") int id, @RequestBody Admin admin) {
        Optional<Admin> part = getAdminById(id);
        if (part.isPresent()) {
            admin.setIdAdmin(id);
            adminService.updateAdmin(admin);
        }else{
            adminService.addAdmin(admin);
            URI uri = URI.create(String.format("http://localhost:8080/deelnemer/%d",
                    id));
            return ResponseEntity.created(uri)
                    .body(admin);
        }
        return (ResponseEntity<?>) ResponseEntity.notFound();
    }
    @GetMapping("/{id}")
    public Optional<Admin> getAdminById(@PathVariable int id) {
        return adminService.findAdminById(id);
    }
    @GetMapping("/all")
    public List<Admin> getAllAdmins() {
        return adminService.findAllAdmins();
    }
    @GetMapping("/username")
    public List<Admin> findAdminsByUsername(@PathVariable String username) {
        return adminService.findAdminByUsername(username);
    }
    @GetMapping("/verwijder/{id}")
    public void deleteAdmin(@PathVariable int id, @RequestBody Admin admin) {
        admin.setIdAdmin(id);
        adminService.deleteAdmin(admin);
    }
}
