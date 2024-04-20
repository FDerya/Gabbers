package dt23.gabbers.repository;

import dt23.gabbers.model.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminDAO {
    public void addAdmin(Admin admin);
    public Optional<Admin> findAdminById(int idAdmin);
    public List<Admin> findAllAdmins();
    public void updateAdmin(Admin admin);
    public Optional<Admin> findAdminByUsername(String username);
    public void deleteAdmin(Admin admin);
}
