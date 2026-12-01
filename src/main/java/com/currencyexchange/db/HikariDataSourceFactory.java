package com.currencyexchange.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public final class HikariDataSourceFactory {

    private static HikariDataSource dataSource;

    private HikariDataSourceFactory() {
    }

    public static void create() {
        if (dataSource != null) {
            return;
        }

        HikariConfig config = new HikariConfig();

        config.setJdbcUrl(System.getenv("JDBC_URL"));
        config.setUsername(System.getenv("POSTGRES_USER"));
        config.setPassword(System.getenv("POSTGRES_PASSWORD"));
        config.setDriverClassName(System.getenv("POSTGRES_DRIVER_CLASS_NAME"));

        dataSource = new HikariDataSource(config);
    }

    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            throw new IllegalStateException("DataSource не инициализирован");
        }

        return dataSource.getConnection();
    }

    public static void close() {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
