package dt23.gabbers.DAO;

import dt23.gabbers.model.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminDAO {
    public void addAdmin(Admin admin, String hash, String salt);
    public Optional<Admin> findAdminById(int idAdmin);
    public List<Admin> findAllAdmins();
    public void updateAdmin(Admin admin);
    public Optional<Admin> findAdminByEmail(String email);
    public void deleteAdmin(Admin admin);
}


