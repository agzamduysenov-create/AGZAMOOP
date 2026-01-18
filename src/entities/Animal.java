package entities;

public class Animal {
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
            System.out.println(name + " is Already adopted");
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