package entities;

public class Dog extends Animal {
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
        return "Dog: " + getName() + ", age: " + getAge() + ", Breed: " + breed + ", Adopted: " + isAdopted();
    }
}