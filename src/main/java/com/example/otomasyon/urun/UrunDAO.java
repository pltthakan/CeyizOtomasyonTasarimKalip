package com.example.otomasyon.urun;

import com.example.otomasyon.UrunFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UrunDAO {
    private final Connection connection;

    public UrunDAO(Connection connection) {
        this.connection = connection;
    }
    
    public List<Urun> urunleriGetir() {
        List<Urun> urunList = new ArrayList<>();
        String sql = "SELECT urun_id, urun_adi, fiyat, attr1, attr2, urun_tipi FROM urun";

        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            while (resultSet.next()) {
                String urunTipi = resultSet.getString("urun_tipi");
                Urun urun = UrunFactory.createUrun(
                        urunTipi,
                        resultSet.getString("urun_adi"),
                        resultSet.getDouble("fiyat"),
                        resultSet.getString("attr1"),
                        resultSet.getString("attr2")
                );
                urunList.add(urun);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return urunList;
    }

    public void urunEkle(Urun urun) {
        String sql = "INSERT INTO urun (urun_adi, fiyat, attr1, attr2, urun_tipi) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, urun.getUrunID());
            preparedStatement.setDouble(2, urun.getFiyat());
            preparedStatement.setString(3, urun.getAttr1());
            preparedStatement.setString(4, urun.getAttr2());
            preparedStatement.setString(5, urun.getClass().getSimpleName());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

