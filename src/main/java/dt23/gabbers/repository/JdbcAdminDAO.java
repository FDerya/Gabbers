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
        int newId = simpleJdbcInsert.execute(mapInsertParameters(admin));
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
                "Insert into Admin(email, username, password) values (?,?,?) where idAdmin = ?";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps =
                    connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, admin.getEmail());
            ps.setString(1, admin.getUsername());
            ps.setString(2, admin.getPassword());
            return ps;
        }, keyHolder);
        int idx = keyHolder.getKey().intValue();
    }


    public List<Admin> findAdminByUsername(String username) {
        String sql = "Select * From Admin;";
        return (List<Admin>) jdbcTemplate.query(sql, new JdbcAdminDAO.AdminRowMapper()).stream().filter(admin -> Boolean.parseBoolean((username)));
    }

    public void deleteAdmin(Admin admin) {
        String sql = "DELETE FROM Admin WHERE idAdmin = :idAdmin";
        Map<String, Object> paramMap = Collections.singletonMap("idAdmin", admin.getIdAdmin());
        jdbcTemplate.update(sql, paramMap);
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
