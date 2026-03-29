package model.repository;

import model.Perfume;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;

public class PerfumeRepository implements IPerfumeRepository {

    @Override
    public int addPerfume(Perfume perfume, int storeID, int stock, boolean available) {
        String perfumeSql = "INSERT INTO perfume (perfumeName, producerName, price, quantityML, imagePath) VALUES (?, ?, ?, ?, ?)";
        String inventorySql = "INSERT INTO storeinventory (storeID, perfumeID, stock, available) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement perfumeStmt =
                         conn.prepareStatement(perfumeSql, Statement.RETURN_GENERATED_KEYS)) {
                perfumeStmt.setString(1, perfume.getPerfumeName());
                perfumeStmt.setString(2, perfume.getProducerName());
                perfumeStmt.setDouble(3, perfume.getPrice());
                perfumeStmt.setInt(4, perfume.getQuantityML());
                perfumeStmt.setString(5, perfume.getImagePath());
                int affectedRows = perfumeStmt.executeUpdate();
                if (affectedRows == 0) {
                    conn.rollback();
                    return -1;
                }
                ResultSet rs = perfumeStmt.getGeneratedKeys();
                int perfumeID = -1;
                if (rs.next()) perfumeID = rs.getInt(1);

                try (PreparedStatement inventoryStmt = conn.prepareStatement(inventorySql)) {
                    inventoryStmt.setInt(1, storeID);
                    inventoryStmt.setInt(2, perfumeID);
                    inventoryStmt.setInt(3, stock);
                    inventoryStmt.setBoolean(4, available);
                    inventoryStmt.executeUpdate();
                }
                conn.commit();
                return perfumeID;
            } catch (SQLException ex) {
                conn.rollback();
                ex.printStackTrace();
                return -1;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }


    @Override
    public int addPerfume(Perfume perfume) {
        // Perfume exists but with no store link
        return addPerfume(perfume, 1, 0, false);
    }
    @Override
    public boolean updatePerfume(Perfume perfume) {
        String sql = "UPDATE perfume SET perfumeName=?, producerName=?, price=?, quantityML=?, imagePath=? WHERE perfumeID=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, perfume.getPerfumeName());
            stmt.setString(2, perfume.getProducerName());
            stmt.setDouble(3, perfume.getPrice());
            stmt.setInt(4, perfume.getQuantityML());
            stmt.setString(5, perfume.getImagePath());
            stmt.setInt(6, perfume.getPerfumeID());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public boolean deletePerfume(int perfumeID) {
        String deleteInventorySql = "DELETE FROM storeinventory WHERE perfumeID = ?";
        String deletePerfumeSql = "DELETE FROM perfume WHERE perfumeID = ?";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement stmt1 = conn.prepareStatement(deleteInventorySql);
                 PreparedStatement stmt2 = conn.prepareStatement(deletePerfumeSql)) {
                stmt1.setInt(1, perfumeID);
                stmt1.executeUpdate();
                stmt2.setInt(1, perfumeID);
                int rows = stmt2.executeUpdate();
                conn.commit();
                return rows > 0;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
                return false;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public List<Perfume> getAllPerfumesSortedByName() {
        List<Perfume> perfumes = new ArrayList<>();
        String sql = "SELECT p.*, ps.storeName, si.stock, si.available " +
                "FROM perfume p " +
                "LEFT JOIN storeinventory si ON p.perfumeID = si.perfumeID " +
                "LEFT JOIN perfumestore ps ON si.storeID = ps.storeID " +
                "ORDER BY p.perfumeName";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                Perfume perfume = new Perfume(
                        rs.getInt("perfumeID"),
                        rs.getString("perfumeName"),
                        rs.getString("producerName"),
                        rs.getDouble("price"),
                        rs.getInt("quantityML"),
                        rs.getString("imagePath")
                );
                // optional - for display
                perfume.setStoreName(rs.getString("storeName"));
                perfume.setStock(rs.getInt("stock"));
                perfume.setAvailable(rs.getBoolean("available"));
                perfumes.add(perfume);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return perfumes;
    }
    @Override
    public List<Perfume> searchPerfumeByName(String name) {
        List<Perfume> perfumes = new ArrayList<>();
        String sql = "SELECT p.*, ps.storeName, si.stock, si.available " +
                "FROM perfume p " +
                "JOIN storeinventory si ON p.perfumeID = si.perfumeID " +
                "JOIN perfumestore ps ON si.storeID = ps.storeID " +
                "WHERE p.perfumeName LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + name + "%");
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
                    perfume.setStoreName(rs.getString("storeName"));
                    perfume.setStock(rs.getInt("stock"));
                    perfume.setAvailable(rs.getBoolean("available"));
                    perfumes.add(perfume);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return perfumes;
    }
}