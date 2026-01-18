import database.*;
import entities.*;
import java.util.List;

/**
 * ASSIGNMENT 3 - Pet Adoption Platform Database
 * Main class demonstrating CRUD operations
 *
 * @author [ТВОЁ ИМЯ СЮДА!]
 * @date January 2026
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("  ASSIGNMENT 3: DATABASE OPERATIONS  ");
        System.out.println("  Pet Adoption Platform (Topic 24)   ");
        System.out.println("====================================\n");

        // Test database connection
        System.out.println("1. Testing Database Connection:");
        System.out.println("----------------------------------------");
        DatabaseConfig.testConnection();
        System.out.println();

        // Initialize DAOs
        AnimalDAO animalDAO = new AnimalDAO();
        AdopterDAO adopterDAO = new AdopterDAO();

        // CREATE operations
        System.out.println("2. CREATE Operations:");
        System.out.println("----------------------------------------");
        Dog dog = new Dog("Rocky", 2, "Husky");
        Cat cat = new Cat("Fluffy", 1, "Gray");
        Adopter adopter = new Adopter("John Doe", 25, 0);

        animalDAO.create(dog);
        animalDAO.create(cat);
        adopterDAO.create(adopter);
        System.out.println();

        // READ operations
        System.out.println("3. READ Operations:");
        System.out.println("----------------------------------------");
        List<Animal> animals = animalDAO.readAll();
        System.out.println("\nAll Animals:");
        for (Animal a : animals) {
            a.Info();
        }

        List<Adopter> adopters = adopterDAO.readAll();
        System.out.println("\nAll Adopters:");
        for (Adopter ad : adopters) {
            ad.Info();
        }
        System.out.println();

        // SEARCH operations
        System.out.println("4. SEARCH Operations:");
        System.out.println("----------------------------------------");
        Animal found = animalDAO.findByName("Buddy");
        if (found != null) {
            System.out.println("Found animal:");
            found.Info();
        }

        Adopter foundAdopter = adopterDAO.findByName("Eskendir");
        if (foundAdopter != null) {
            System.out.println("Found adopter:");
            foundAdopter.Info();
        }
        System.out.println();

        // UPDATE operations
        System.out.println("5. UPDATE Operations:");
        System.out.println("----------------------------------------");
        animalDAO.update("Buddy", true);  // Mark as adopted
        adopterDAO.update("Eskendir", 2); // Update adopted pets count
        System.out.println();

        // Verify updates
        System.out.println("6. Verify Updates:");
        System.out.println("----------------------------------------");
        Animal updated = animalDAO.findByName("Buddy");
        if (updated != null) {
            System.out.println("Updated animal:");
            updated.Info();
        }
        System.out.println();

        // DELETE operations
        System.out.println("7. DELETE Operations:");
        System.out.println("----------------------------------------");
        animalDAO.delete("Rocky");
        adopterDAO.delete("John Doe");
        System.out.println();

        // Final state
        System.out.println("8. Final Database State:");
        System.out.println("----------------------------------------");
        List<Animal> finalAnimals = animalDAO.readAll();
        System.out.println("Total animals: " + finalAnimals.size());

        List<Adopter> finalAdopters = adopterDAO.readAll();
        System.out.println("Total adopters: " + finalAdopters.size());
        System.out.println();

        System.out.println("====================================");
        System.out.println("     ALL OPERATIONS COMPLETED       ");
        System.out.println("====================================");
    }
}