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

    // CREATE

    public void addAdmin(Admin admin) {
        SimpleJdbcInsert simpleJdbcInsert = new SimpleJdbcInsert(dataSource);
        simpleJdbcInsert.withTableName("Admin").usingGeneratedKeyColumns("idAdmin");
        int newId = simpleJdbcInsert.executeAndReturnKey(mapInsertParameters(admin)).intValue();
        admin.setIdAdmin(newId);
    }

    // READ

    public Optional<Admin> findAdminById(int idAdmin) {
        String sql = "Select * from Admin where idAdmin = ?;";
        List<Admin> resultList =
                jdbcTemplate.query(sql, new AdminRowMapper(), idAdmin);
        if (resultList.isEmpty()) {
            return Optional.empty();
        } else {
            return Optional.of(resultList.get(0));
        }
    }

    public boolean findEmail(String email) {
        String sql = "Select COUNT(*) from Admin where email=?;";
        int count = jdbcTemplate.queryForObject(sql, Integer.class, email);
        return count > 0;
    }

    public Optional<Admin> findAdminByEmail(String email) {
        String sql = "Select * From Gabbers.Admin where email = ?;";
        List<Admin> resultList =
                jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper(), email);
        if (resultList.isEmpty()) {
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
        String sql = "SELECT hash FROM Admin WHERE email = ?";
        return jdbcTemplate.query(sql, new Object[]{username}, rs -> {
            if (rs.next()) {
                return rs.getString("hash").trim();
            } else {
                return null;
            }
        });
    }

    // UPDATE

    public void updateAdmin(Admin admin) {
        String sql =
                "Update Admin SET email = ?, firstname = ?, prefix = ?, lastname = ? where idAdmin = ?;";
        jdbcTemplate.update(sql, admin.getEmail(), admin.getFirstname(), admin.getPrefix(), admin.getLastname(), admin.getIdAdmin());
    }

    // DELETE

    public void deleteAdmin(Admin admin) {
        String sql = "DELETE FROM Gabbers.Admin WHERE idAdmin = ?;";
        jdbcTemplate.update(sql, admin.getIdAdmin());
    }

    // LIST

    public List<Admin> findAllAdmins() {
        String sql = "Select * From Admin;";
        return jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper());
    }


    private Map<String, Object> mapInsertParameters(Admin admin) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("email", admin.getEmail());
        insertParameters.put("firstname", admin.getFirstname());
        insertParameters.put("prefix", admin.getPrefix());
        insertParameters.put("lastname", admin.getLastname());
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
                    resultSet.getString("firstname"),
                    resultSet.getString("prefix"),
                    resultSet.getString("lastname"),
                    resultSet.getString("hash"),
                    resultSet.getString("salt")
                    );
        }
    }
}
