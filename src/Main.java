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