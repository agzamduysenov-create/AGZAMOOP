package database;

import entities.Adopter;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Adopter entity
 * Implements CRUD operations for Assignment 3
 */
public class AdopterDAO {

    // CREATE - Add adopter to database
    public void create(Adopter adopter) {
        String sql = "INSERT INTO adopters (name, age, adopted_pets) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, adopter.getName());
            pstmt.setInt(2, adopter.getAge());
            pstmt.setInt(3, adopter.getAdoptedPets());

            pstmt.executeUpdate();
            System.out.println("✓ CREATE: Adopter added - " + adopter.getName());

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // READ - Get all adopters
    public List<Adopter> readAll() {
        List<Adopter> adopters = new ArrayList<>();
        String sql = "SELECT * FROM adopters";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String name = rs.getString("name");
                int age = rs.getInt("age");
                int adoptedPets = rs.getInt("adopted_pets");

                adopters.add(new Adopter(name, age, adoptedPets));
            }

            System.out.println("✓ READ: Retrieved " + adopters.size() + " adopters");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return adopters;
    }

    // READ - Find by name
    public Adopter findByName(String name) {
        String sql = "SELECT * FROM adopters WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("✓ READ: Found adopter - " + name);
                return new Adopter(
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getInt("adopted_pets")
                );
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return null;
    }

    // UPDATE - Update adopted pets count
    public void update(String name, int adoptedPets) {
        String sql = "UPDATE adopters SET adopted_pets = ? WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, adoptedPets);
            pstmt.setString(2, name);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ UPDATE: Adopter updated - " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // DELETE - Remove adopter
    public void delete(String name) {
        String sql = "DELETE FROM adopters WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ DELETE: Adopter removed - " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}