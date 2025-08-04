package hays.matthew.demo;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariDataSource;

import hays.matthew.demo.dao.DAO;
import hays.matthew.demo.dao.DemoDAO;
import hays.matthew.demo.model.Person;

public class Demo {
    public static void main(String[] args) {
        try (HikariDataSource ds = DataSourceFactory.fromClassPathProps("application.properties")) {
            AppConfig.initialize(ds);

            DAO dao = DemoDAO.getInstance();
            Person person = dao.create(new Person(null, "Tom", "a@b.c", 45));
            System.out.printf("Object created: %s\n", person);
        }
    }
}