package com.b1g4.entrysense.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Riddell Isaac C. Soriano
 */
public class RFIDDatabasePool {
    private static HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setUsername("root");
        config.setJdbcUrl("jdbc:mysql://localhost:3306/entry_sense_system");
        config.setPassword("");
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(10);
        dataSource = new HikariDataSource(config);
    }

    public static Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }
}
