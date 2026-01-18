package entities;

public class Cat extends Animal {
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
        System.out.println("Cat: " + getName() + ", age: " + getAge() + ", Color: " + color + ", Adopted: " + isAdopted());
    }

    @Override
    public String toString() {
        return "Cat: " + getName() + ", Age: " + getAge() + ", Color: " + color + ", Adopted: " + isAdopted();
    }
}