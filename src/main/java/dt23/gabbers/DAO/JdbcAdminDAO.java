package dt23.gabbers.DAO;

import dt23.gabbers.model.Admin;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcAdminDAO implements AdminDAO {
    JdbcTemplate jdbcTemplate;

    DataSource dataSource;

    @Autowired
    public JdbcAdminDAO(JdbcTemplate jdbcTemplate, DataSource dataSource) {
        this.jdbcTemplate = jdbcTemplate;
        this.dataSource = dataSource;
    }

    public void addAdmin(Admin admin) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("Admin").usingGeneratedKeyColumns("idAdmin");
        int newId = simpleJdbcInsert.execute(mapInsertParameters(admin))+10;
        admin.setIdAdmin(newId);
    }

    public Admin findAdminById(int idAdmin) {
        String sql = "Select * from Admin where idAdmin = ?;";
        List<Admin> resultList =
                jdbcTemplate.query(sql, new AdminRowMapper(), idAdmin);
        if (resultList.isEmpty()) {
            return null;
        } else {
            return resultList.get(0);
        }
    }


    public boolean findUsername(String username) {
        String sql = "Select * from Admin where username=?;";
        List<Admin> resultList = jdbcTemplate.query(sql, new AdminRowMapper(), username);
        return !resultList.isEmpty();
    }

    public boolean findEmail(String email) {
        String sql = "Select COUNT(*) from Admin where email=?;";
        int count = jdbcTemplate.queryForObject(sql, Integer.class, email);
        return count > 0;
    }

    public List<Admin> findAllAdmins() {
        String sql = "Select * From Admin;";
        return jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper());
    }

    public void updateAdmin(Admin admin) {
        String sql = "UPDATE Admin SET email = ?, username = ?, hash = ?, salt = ? WHERE idAdmin = ?";
        jdbcTemplate.update(sql, admin.getEmail(), admin.getUsername(), admin.getHash(), admin.getSalt(), admin.getIdAdmin());
    }

    public Optional<Admin> findAdminByUsername(String username) {
        String sql = "Select * From Gabbers.Admin where username = ?;";
        List<Admin> resultList =
                jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper(), username);
        if (resultList.size() == 0) {
            return Optional.empty();
        } else {
            return Optional.of(resultList.get(0));
        }
    }

    public String getSalt(String username) {
        String sql = "SELECT salt FROM Admin WHERE userName = ?";
        return jdbcTemplate.query(sql, new Object[]{username}, rs -> {
            if (rs.next()) {
                return rs.getString("salt").trim();
            } else {
                return null;
            }
        });
    }

    public String getHash(String username) {
        String sql = "SELECT hash FROM Admin WHERE userName = ?";
        return jdbcTemplate.query(sql, new Object[]{username}, rs -> {
            if (rs.next()) {
                return rs.getString("hash").trim();
            } else {
                return null;
            }
        });
    }

    public void deleteAdmin(Admin admin) {
        String sql = "DELETE FROM Gabbers.Admin WHERE idAdmin = ?;";
        jdbcTemplate.update(sql, admin.getIdAdmin());
    }
    private Map<String, Object> mapInsertParameters(Admin admin) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("idAdmin", admin.getIdAdmin());
        insertParameters.put("email", admin.getEmail());
        insertParameters.put("username", admin.getUsername());
        insertParameters.put("hash", admin.getHash());
        insertParameters.put("salt", admin.getSalt());
        return insertParameters;
    }
    private class AdminRowMapper implements RowMapper<Admin> {
        @Override
        public Admin mapRow(ResultSet resultSet, int rowNumber)
                throws SQLException {
            return new Admin(resultSet.getInt("idAdmin"),
                    resultSet.getString("email"),
                    resultSet.getString("username"),
                    resultSet.getString("hash"),
                    resultSet.getString("salt"));
        }
    }
}
