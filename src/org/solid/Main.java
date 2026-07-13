package org.solid;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
      
        paymentGateway gateway = new esewa();
        gateway.connection();

        DbConfig cfg = DbConfig.fromEnv();
        ConnectionProvider provider = new PostgresConnector(cfg);

        try (Connection conn = provider.getConnection()) {
            System.out.println("DB connected: " + (conn != null && !conn.isClosed()));
        } catch (SQLException e) {
            System.out.println("DB connection failed: " + e.getMessage());
        }
    }
}