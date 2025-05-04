package com.example.otomasyon.veritabani;

import java.sql.*;

public class DBConnection {
    private static DBConnection instance;
    private Connection connection;
    private final String url = "jdbc:postgresql://localhost:5432/ceyizciotomasyonu"; // Veritabanı adı
    private final String username = "postgres";  // PostgreSQL kullanıcı adı
    private final String password = "123456taha";  // PostgreSQL şifresi

    // Private constructor, singleton pattern
    private DBConnection() {
        try {
            connection = DriverManager.getConnection(url, username, password);
            System.out.println("Veritabanına başarıyla bağlanıldı.");
        } catch (SQLException e) {
            System.err.println("Veritabanına bağlanırken hata oluştu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Singleton instance method
    public static DBConnection getInstance() {
        if (instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    // Get connection method
    public Connection getConnection() {
        if (connection == null) {
            System.err.println("Veritabanı bağlantısı başarısız. Lütfen bağlantı ayarlarını kontrol edin.");
        }
        return connection;
    }
}
