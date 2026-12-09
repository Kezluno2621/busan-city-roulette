package com.cityroulette.tools;

import java.sql.*;
import java.util.*;

public final class ReadOnlyDataVerificationMain {
    private static final List<String> TABLES = List.of("places", "place_sources");

    private ReadOnlyDataVerificationMain() {
    }

    public static void main(String[] args) throws Exception {
        String host = required("DB_HOST"), port = required("DB_PORT"), database = required("DB_NAME");
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?connectionTimeZone=Asia/Seoul&characterEncoding=UTF-8";
        try (Connection connection = DriverManager
                .getConnection(url, required("DB_USERNAME"), required("DB_PASSWORD"))) {
            connection.setReadOnly(true);
            connection.setAutoCommit(false);
            System.out
                    .println("DATA_DB connected=true product=" + connection.getMetaData().getDatabaseProductName()
                            + " version=" + connection.getMetaData().getDatabaseProductVersion());
            Set<String> existing = existingTables(connection);
            for (String table : TABLES)
                System.out
                        .println("DATA_TABLE " + table + " exists=" + existing.contains(table)
                                + (existing.contains(table) ? " count=" + count(connection, table) : ""));
            if (existing.contains("places")) {
                Set<String> columns = existingColumns(connection, "places");
                if (columns.containsAll(List.of("latitude", "longitude")))
                    System.out
                            .println("DATA_PLACE coordinates=" + scalar(connection,
                                    "SELECT COUNT(*) FROM places WHERE latitude IS NOT NULL AND longitude IS NOT NULL"));
                else
                    System.out.println("DATA_PLACE coordinates=unavailable");
                if (columns.contains("category"))
                    grouped(connection,
                            "SELECT COALESCE(category,'(UNKNOWN)'),COUNT(*) FROM places GROUP BY category ORDER BY category",
                            "DATA_CATEGORY");
                else
                    System.out.println("DATA_CATEGORY unavailable=true");
                if (columns.contains("district"))
                    grouped(connection,
                            "SELECT COALESCE(district,'(UNKNOWN)'),COUNT(*) FROM places GROUP BY district ORDER BY district",
                            "DATA_DISTRICT");
                else
                    System.out.println("DATA_DISTRICT unavailable=true");
            }
            if (existing.contains("flyway_schema_history"))
                System.out
                        .println("DATA_FLYWAY latestVersion=" + textScalar(connection,
                                "SELECT COALESCE(MAX(version),'NONE') FROM flyway_schema_history WHERE success=1"));
            connection.rollback();
        }
    }

    private static Set<String> existingTables(Connection connection) throws SQLException {
        Set<String> result = new HashSet<>();
        try (ResultSet rows = connection
                .getMetaData()
                .getTables(connection.getCatalog(), null, "%", new String[] { "TABLE" })) {
            while (rows.next())
                result.add(rows.getString("TABLE_NAME").toLowerCase(Locale.ROOT));
        }
        return result;
    }

    private static Set<String> existingColumns(Connection connection, String table) throws SQLException {
        Set<String> result = new HashSet<>();
        try (ResultSet rows = connection.getMetaData().getColumns(connection.getCatalog(), null, table, "%")) {
            while (rows.next())
                result.add(rows.getString("COLUMN_NAME").toLowerCase(Locale.ROOT));
        }
        return result;
    }

    private static long count(Connection connection, String table) throws SQLException {
        return scalar(connection, "SELECT COUNT(*) FROM " + table);
    }

    private static long scalar(Connection connection, String sql) throws SQLException {
        try (Statement statement = connection.createStatement(); ResultSet row = statement.executeQuery(sql)) {
            row.next();
            return row.getLong(1);
        }
    }

    private static String textScalar(Connection connection, String sql) throws SQLException {
        try (Statement statement = connection.createStatement(); ResultSet row = statement.executeQuery(sql)) {
            row.next();
            return safe(row.getString(1));
        }
    }

    private static void grouped(Connection connection, String sql, String prefix) throws SQLException {
        try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery(sql)) {
            while (rows.next())
                System.out.println(prefix + " value=" + safe(rows.getString(1)) + " count=" + rows.getLong(2));
        }
    }

    private static String safe(String value) {
        return value == null ? "(UNKNOWN)" : value.replace('\n', ' ').replace('\r', ' ');
    }

    private static String required(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank())
            throw new IllegalStateException(name + " is not configured");
        return value;
    }

}
