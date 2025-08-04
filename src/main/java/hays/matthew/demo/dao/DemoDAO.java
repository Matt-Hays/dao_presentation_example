package hays.matthew.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import hays.matthew.demo.AppConfig;
import hays.matthew.demo.model.Person;

public class DemoDAO implements DAO {
    private DataSource ds;

    private DemoDAO(DataSource ds) {
        this.ds = ds;
    }

    public static DemoDAO getInstance() {
        return Holder.INSTANCE;
    }

    public Person create(Person person) {
        String sql = "INSERT INTO person(name, email, age) VALUES (?,?,?)";
        try (Connection c = ds.getConnection();
                PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, person.name());
            ps.setString(2, person.email());
            ps.setInt(3, person.age());
            int rowCount = ps.executeUpdate();
            if (rowCount != 1)
                throw new SQLException("Unexpected row count.");

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (!keys.next())
                    throw new SQLException("No generated key.");
                long id = keys.getLong(1);
                return new Person(id, person.name(), person.email(), person.age());
            }
        } catch (SQLException e) {
            throw new RuntimeException("create failed", e);
        }
    }

    private static final class Holder {
        private static final DemoDAO INSTANCE;

        static {
            INSTANCE = new DemoDAO(AppConfig.getDataSource());
        }
    }
}
