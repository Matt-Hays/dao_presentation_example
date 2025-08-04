package hays.matthew.demo;

import java.io.InputStream;
import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public final class DataSourceFactory {
    private DataSourceFactory() {
    }

    public static HikariDataSource fromClassPathProps(String propsPath) {
        try (InputStream in = Thread.currentThread()
                .getContextClassLoader().getResourceAsStream(propsPath)) {
            if (in == null)
                throw new IllegalStateException("Missing props: " + propsPath);
            Properties p = new Properties();
            p.load(in);

            HikariConfig cfg = new HikariConfig();
            cfg.setJdbcUrl(p.getProperty("db.url"));
            cfg.setUsername(p.getProperty("db.user"));
            cfg.setPassword(p.getProperty("db.password"));
            cfg.setMaximumPoolSize(Integer.parseInt(p.getProperty("db.pool.size", "10")));

            return new HikariDataSource(cfg);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}