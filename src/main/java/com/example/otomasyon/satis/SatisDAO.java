package com.example.otomasyon.satis;

import com.example.otomasyon.veritabani.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SatisDAO {
    private final Connection connection;

    // Constructor'da DBConnection'dan alınan bağlantıyı kullanıyoruz
    public SatisDAO(Connection connection) {
        this.connection = DBConnection.getInstance().getConnection();
    }

    // Satışı veritabanına ekle
    public int satisEkle(Satis satis) {
        String sql = "INSERT INTO satis (toplam_tutar, satis_tipi, satis_tarihi) VALUES (?, ?, ?) RETURNING satis_id";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setDouble(1, satis.getToplamTutar());
            preparedStatement.setString(2, satis.getSatisTipi());
            preparedStatement.setDate(3, new java.sql.Date(satis.getSatisTarihi().getTime()));

            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            if (generatedKeys.next()) {
                return generatedKeys.getInt(1); // Yeni eklenen satırın ID'si
            }
        } catch (SQLException e) {
            System.out.println("Satış eklerken hata oluştu: " + e.getMessage());
        }
        return -1; // Hata durumunda -1 dönebiliriz.
    }

    // Satışları getir
    public List<Satis> satislariGetir() {
        List<Satis> satisList = new ArrayList<>();
        String sql = "SELECT satis_id, toplam_tutar, satis_tipi, satis_tarihi FROM satis";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                Satis satis = new Satis(
                        resultSet.getInt("satis_id"),
                        resultSet.getDouble("toplam_tutar"),
                        resultSet.getString("satis_tipi"),
                        resultSet.getDate("satis_tarihi")
                );
                satisList.add(satis);
            }
        } catch (SQLException e) {
            System.out.println("Satışları getirirken hata oluştu: " + e.getMessage());
        }

        return satisList;
    }
}
