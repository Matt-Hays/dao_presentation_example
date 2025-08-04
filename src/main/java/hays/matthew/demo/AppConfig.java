package hays.matthew.demo;

import javax.sql.DataSource;

public final class AppConfig {
    private static DataSource DATA_SOURCE;

    private AppConfig() {
    }

    public static DataSource getDataSource() {
        return DATA_SOURCE;
    }

    public static void initialize(DataSource dataSource) {
        DATA_SOURCE = dataSource;
    }
}
