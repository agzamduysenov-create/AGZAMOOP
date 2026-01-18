package entities;

public class Adopter extends Person {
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
            System.out.println(getName() + " is Eligible to adopt pets");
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