package dt23.gabbers.repository;

import dt23.gabbers.model.Admin;
import dt23.gabbers.model.Participant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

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

    public Optional<Admin> findAdminById(int idAdmin) {
        String sql = "Select * from Admin where idAdmin = ?;";
        List<Admin> resultList =
                jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper(), idAdmin);
        if (resultList.size() == 0) {
            return Optional.empty();
        } else {
            return Optional.of(resultList.get(0));
        }
    }

    public List<Admin> findAllAdmins() {
        String sql = "Select * From Admin;";
        return jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper());
    }

    public void updateAdmin(Admin admin) {
        String sql =
                "Update Admin SET email = ?, username = ?, password = ? where idAdmin = ?;";
        jdbcTemplate.update(sql, admin.getEmail(), admin.getUsername(), admin.getPassword(), admin.getIdAdmin());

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

    public void deleteAdmin(Admin admin) {
        String sql = "DELETE FROM Gabbers.Admin WHERE idAdmin = ?;";
        jdbcTemplate.update(sql, admin.getIdAdmin());
    }
    private Map<String, Object> mapInsertParameters(Admin admin) {
        Map<String, Object> insertParameters = new HashMap<>();
        insertParameters.put("email", admin.getEmail());
        insertParameters.put("username", admin.getUsername());
        insertParameters.put("password", admin.getPassword());
        return insertParameters;
    }
    private class AdminRowMapper implements RowMapper<Admin> {
        @Override
        public Admin mapRow(ResultSet resultSet, int rowNumber)
                throws SQLException {
            return new Admin(resultSet.getInt("idAdmin"),
                    resultSet.getString("email"),
                    resultSet.getString("username"),
                    resultSet.getString("password"));
        }
    }
}
