package database;

import entities.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Animal entity
 * Implements CRUD operations for Assignment 3
 */
public class AnimalDAO {

    // CREATE - Add animal to database
    public void create(Animal animal) {
        String sql = "INSERT INTO animals (name, age, animal_type, breed_or_color, adopted) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, animal.getName());
            pstmt.setInt(2, animal.getAge());

            if (animal instanceof Dog) {
                pstmt.setString(3, "Dog");
                pstmt.setString(4, ((Dog) animal).getBreed());
            } else if (animal instanceof Cat) {
                pstmt.setString(3, "Cat");
                pstmt.setString(4, ((Cat) animal).getColor());
            }

            pstmt.setBoolean(5, animal.isAdopted());
            pstmt.executeUpdate();

            System.out.println("✓ CREATE: Animal added - " + animal.getName());

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // READ - Get all animals
    public List<Animal> readAll() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animals";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                animals.add(mapResultSet(rs));
            }

            System.out.println("✓ READ: Retrieved " + animals.size() + " animals");

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return animals;
    }

    // READ - Find by name
    public Animal findByName(String name) {
        String sql = "SELECT * FROM animals WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println("✓ READ: Found animal - " + name);
                return mapResultSet(rs);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }

        return null;
    }

    // UPDATE - Update adoption status
    public void update(String name, boolean adopted) {
        String sql = "UPDATE animals SET adopted = ? WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setBoolean(1, adopted);
            pstmt.setString(2, name);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ UPDATE: Animal status updated - " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // DELETE - Remove animal
    public void delete(String name) {
        String sql = "DELETE FROM animals WHERE name = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, name);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✓ DELETE: Animal removed - " + name);
            }

        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // Helper method to map ResultSet to Animal object
    private Animal mapResultSet(ResultSet rs) throws SQLException {
        String name = rs.getString("name");
        int age = rs.getInt("age");
        String type = rs.getString("animal_type");
        String breedOrColor = rs.getString("breed_or_color");
        boolean adopted = rs.getBoolean("adopted");

        Animal animal;
        if ("Dog".equals(type)) {
            animal = new Dog(name, age, breedOrColor);
        } else {
            animal = new Cat(name, age, breedOrColor);
        }

        animal.setAdopted(adopted);
        return animal;
    }

    // Get only available animals (not adopted)
    public List<Animal> getAvailableAnimals() {
        List<Animal> animals = new ArrayList<>();
        String sql = "SELECT * FROM animals WHERE adopted = FALSE";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Animal animal = mapResultSet(rs);
                if (animal != null) {
                    animals.add(animal);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error reading available animals: " + e.getMessage());
        }

        return animals;
    }
}