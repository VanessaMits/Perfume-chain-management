package model.repository;

import model.PerfumeStore;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StoreRepository implements IStoreRepository {

    @Override
    public boolean addStore(PerfumeStore store) {
        String sql = "INSERT INTO perfumestore (storeName, city, address, phone) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, store.getStoreName());
            stmt.setString(2, store.getCity());
            stmt.setString(3, store.getAddress());
            stmt.setString(4, store.getPhone());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateStore(PerfumeStore store) {
        String sql = "UPDATE perfumestore SET storeName=?, city=?, address=?, phone=? WHERE storeID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, store.getStoreName());
            stmt.setString(2, store.getCity());
            stmt.setString(3, store.getAddress());
            stmt.setString(4, store.getPhone());
            stmt.setInt(5, store.getStoreID());

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteStore(int storeID) {
        String sql = "DELETE FROM perfumestore WHERE storeID=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, storeID);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<PerfumeStore> getAllStores() {
        List<PerfumeStore> stores = new ArrayList<>();
        String sql = "SELECT * FROM perfumestore ORDER BY storeName";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                PerfumeStore store = new PerfumeStore(
                        rs.getInt("storeID"),
                        rs.getString("storeName"),
                        rs.getString("city"),
                        rs.getString("address"),
                        rs.getString("phone")
                );
                stores.add(store);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return stores;
    }
}