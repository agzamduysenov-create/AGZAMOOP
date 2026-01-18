package entities;

import java.util.ArrayList;

public class Shelter {
    private String name;
    private String location;
    private int capacity;
    private ArrayList<Animal> animals;
    private ArrayList<Adopter> adopters;

    public Shelter(String name, String location, int capacity) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.animals = new ArrayList<>();
        this.adopters = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void checkCapacity() {
        if (capacity > 20) {
            System.out.println("Shelter has sufficient capacity");
        } else {
            System.out.println("Shelter capacity is limited");
        }
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    public void addAdopter(Adopter adopter) {
        adopters.add(adopter);
    }

    public Animal findAnimalByName(String name) {
        for (Animal animal : animals) {
            if (animal.getName().equalsIgnoreCase(name)) {
                return animal;
            }
        }
        return null;
    }

    public void showAvailableAnimals() {
        System.out.println("\nAvailable Animals:");
        for (Animal animal : animals) {
            if (!animal.isAdopted()) {
                animal.Info();
            }
        }
    }

    public void showDogs() {
        System.out.println("\nDogs:");
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                animal.Info();
            }
        }
    }

    public void showCats() {
        System.out.println("\nCats:");
        for (Animal animal : animals) {
            if (animal instanceof Cat) {
                animal.Info();
            }
        }
    }

    public void showYoungAnimals(int maxAge) {
        System.out.println("\nAnimals younger than " + maxAge + ":");
        for (Animal animal : animals) {
            if (animal.getAge() < maxAge) {
                animal.Info();
            }
        }
    }

    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            for (int j = 0; j < animals.size() - i - 1; j++) {
                if (animals.get(j).getAge() > animals.get(j + 1).getAge()) {
                    Animal temp = animals.get(j);
                    animals.set(j, animals.get(j + 1));
                    animals.set(j + 1, temp);
                }
            }
        }
    }

    public void showAllAnimals() {
        System.out.println("\nAll Animals:");
        for (Animal animal : animals) {
            animal.Info();
        }
    }

    public void Info() {
        System.out.println("Shelter: " + name + ", location: " + location + ", Capacity: " + capacity);
    }

    @Override
    public String toString() {
        return "Shelter: " + name + ", Location: " + location + ", Capacity: " + capacity;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Shelter)) return false;
        Shelter other = (Shelter) obj;
        return this.name.equals(other.name) && this.location.equals(other.location);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + location.hashCode();
    }
}