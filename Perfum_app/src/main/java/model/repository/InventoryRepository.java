package model.repository;

import model.Perfume;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InventoryRepository implements IInventoryRepository {


    @Override
    public List<Perfume> getPerfumesByStore(int storeID) {
        List<Perfume> perfumes = new ArrayList<>();

        String sql = "SELECT p.* " +
                "FROM perfume p " +
                "JOIN storeinventory si ON p.perfumeID = si.perfumeID " +
                "WHERE si.storeID = ? " +
                "ORDER BY p.perfumeName";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return perfumes;
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, storeID);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Perfume perfume = new Perfume(
                                rs.getInt("perfumeID"),
                                rs.getString("perfumeName"),
                                rs.getString("producerName"),
                                rs.getDouble("price"),
                                rs.getInt("quantityML"),
                                rs.getString("imagePath")
                        );
                        perfumes.add(perfume);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return perfumes;
    }

    @Override
    public List<Perfume> filterByProducer(int storeID, String producerName) {
        List<Perfume> perfumes = new ArrayList<>();

        String sql = "SELECT p.* " +
                "FROM perfume p " +
                "JOIN storeinventory si ON p.perfumeID = si.perfumeID " +
                "WHERE si.storeID = ? AND p.producerName LIKE ? " +
                "ORDER BY p.perfumeName";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return perfumes;
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, storeID);
                stmt.setString(2, "%" + producerName + "%");

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Perfume perfume = new Perfume(
                                rs.getInt("perfumeID"),
                                rs.getString("perfumeName"),
                                rs.getString("producerName"),
                                rs.getDouble("price"),
                                rs.getInt("quantityML"),
                                rs.getString("imagePath")
                        );
                        perfumes.add(perfume);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return perfumes;
    }

    public boolean addInventory(int storeID, int perfumeID, int stock, boolean available) {
        String sql = "INSERT INTO storeinventory (storeID, perfumeID, stock, available) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, storeID);
            stmt.setInt(2, perfumeID);
            stmt.setInt(3, stock);
            stmt.setBoolean(4, available);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Perfume> filterByAvailability(int storeID, boolean available) {
        List<Perfume> perfumes = new ArrayList<>();

        String sql = "SELECT p.* " +
                "FROM perfume p " +
                "JOIN storeinventory si ON p.perfumeID = si.perfumeID " +
                "WHERE si.storeID = ? AND si.available = ? " +
                "ORDER BY p.perfumeName";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return perfumes;
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, storeID);
                stmt.setBoolean(2, available);

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Perfume perfume = new Perfume(
                                rs.getInt("perfumeID"),
                                rs.getString("perfumeName"),
                                rs.getString("producerName"),
                                rs.getDouble("price"),
                                rs.getInt("quantityML"),
                                rs.getString("imagePath")
                        );
                        perfumes.add(perfume);
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return perfumes;
    }

    @Override
    public List<String> getStoresWherePerfumeAvailable(String perfumeName) {
        List<String> stores = new ArrayList<>();

        String sql = "SELECT ps.storeName " +
                "FROM perfumestore ps " +
                "JOIN storeinventory si ON ps.storeID = si.storeID " +
                "JOIN perfume p ON si.perfumeID = p.perfumeID " +
                "WHERE p.perfumeName LIKE ? AND si.available = 1 " +
                "ORDER BY ps.storeName";

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                return stores;
            }

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, "%" + perfumeName + "%");

                try (ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        stores.add(rs.getString("storeName"));
                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return stores;
    }
}