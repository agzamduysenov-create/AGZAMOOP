import java.util.*;

class Animal {
    private String name;
    private int age;
    private boolean adopted;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        this.adopted = false;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public void checkAdoptionStatus() {
        if (adopted) {
            System.out.println(name + " is already adopted");
        } else {
            System.out.println(name + " is available for adoption");
        }
    }

    public void Info() {
        System.out.println("Animal: " + name + ", Age: " + age + ", Adopted: " + adopted);
    }

    @Override
    public String toString() {
        return "Animal: " + name + ", Age: " + age + ", Adopted: " + adopted;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Animal)) return false;
        Animal other = (Animal) obj;
        return this.name.equals(other.name) && this.age == other.age;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}

class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    @Override
    public void Info() {
        System.out.println("Dog: " + getName() + ", Age: " + getAge() + ", Breed: " + breed + ", Adopted: " + isAdopted());
    }

    @Override
    public String toString() {
        return "Dog: " + getName() + ", Age: " + getAge() + ", Breed: " + breed + ", Adopted: " + isAdopted();
    }
}

class Cat extends Animal {
    private String color;

    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    @Override
    public void Info() {
        System.out.println("Cat: " + getName() + ", Age: " + getAge() + ", Color: " + color + ", Adopted: " + isAdopted());
    }

    @Override
    public String toString() {
        return "Cat: " + getName() + ", Age: " + getAge() + ", Color: " + color + ", Adopted: " + isAdopted();
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void Info() {
        System.out.println("Person: " + name + ", Age: " + age);
    }

    @Override
    public String toString() {
        return "Person: " + name + ", Age: " + age;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (!(obj instanceof Person)) return false;
        Person other = (Person) obj;
        return this.name.equals(other.name) && this.age == other.age;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }
}

class Adopter extends Person {
    private int adoptedPets;

    public Adopter(String name, int age, int adoptedPets) {
        super(name, age);
        this.adoptedPets = adoptedPets;
    }

    public int getAdoptedPets() {
        return adoptedPets;
    }

    public void adoptPet() {
        adoptedPets++;
    }

    public void checkEligibility() {
        if (getAge() >= 18) {
            System.out.println(getName() + " is eligible to adopt pets");
        } else {
            System.out.println(getName() + " is NOT eligible to adopt pets");
        }
    }

    public void adoptAnimal(Animal animal) {
        if (getAge() < 18) {
            System.out.println(getName() + " is NOT eligible to adopt pets");
            return;
        }
        if (animal.isAdopted()) {
            System.out.println(animal.getName() + " is already adopted");
            return;
        }
        animal.setAdopted(true);
        adoptedPets++;
        System.out.println(getName() + " adopted " + animal.getName());
    }

    @Override
    public void Info() {
        System.out.println("Adopter: " + getName() + ", Age: " + getAge() + ", Adopted pets: " + adoptedPets);
    }

    @Override
    public String toString() {
        return "Adopter: " + getName() + ", Age: " + getAge() + ", Adopted pets: " + adoptedPets;
    }
}

class Shelter {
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
        System.out.println("Shelter: " + name + ", Location: " + location + ", Capacity: " + capacity);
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

public class Main {
    public static void main(String[] args) {

        Dog d1 = new Dog("Buddy", 3, "Golden Retriever");
        Dog d2 = new Dog("Max", 5, "German Shepherd");
        Cat c1 = new Cat("Whiskers", 2, "White");
        Cat c2 = new Cat("Luna", 4, "Black");

        d1.Info();
        d2.Info();
        c1.Info();
        c2.Info();

        d1.checkAdoptionStatus();

        System.out.println();

        Adopter a1 = new Adopter("Amir", 17, 0);
        Adopter a2 = new Adopter("Eskendir", 21, 1);

        a1.Info();
        a2.Info();

        a1.checkEligibility();
        a2.checkEligibility();

        System.out.println();

        Shelter s1 = new Shelter("Happy Paws", "Astana", 15);
        Shelter s2 = new Shelter("Animal Care", "Almaty", 30);

        s1.Info();
        s2.Info();

        s1.checkCapacity();
        s2.checkCapacity();

        System.out.println();

        s1.addAnimal(d1);
        s1.addAnimal(d2);
        s1.addAnimal(c1);
        s1.addAnimal(c2);

        s1.addAdopter(a1);
        s1.addAdopter(a2);

        s1.showAllAnimals();

        s1.showDogs();

        s1.showCats();

        s1.showYoungAnimals(4);

        System.out.println("\nSearching for Max:");
        Animal found = s1.findAnimalByName("Max");
        if (found != null) {
            found.Info();
        }

        System.out.println("\nAdoption process:");
        a1.adoptAnimal(d1);
        a2.adoptAnimal(d1);
        a2.adoptAnimal(c1);

        s1.showAvailableAnimals();

        System.out.println("\nSorting by age:");
        s1.sortAnimalsByAge();
        s1.showAllAnimals();

        System.out.println();
        System.out.println(d1.toString());
        System.out.println(a2.toString());

        System.out.println();
        Dog d3 = new Dog("Buddy", 3, "Golden Retriever");
        System.out.println("d1 equals d3: " + d1.equals(d3));
        System.out.println("d1 hashCode: " + d1.hashCode());
        System.out.println("d3 hashCode: " + d3.hashCode());
    }
}