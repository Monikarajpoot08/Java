/* 12. Write a Java program to demonstrate the basic concepts of encapsulation, inheritance and
polymorphism using a suitable example.*/
class Animal {
    private String name;   // Encapsulation
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    void sound() {
        System.out.println("Animal makes a sound");
    }}
class Dog extends Animal {       // Inheritance
    @Override
    void sound() {              // Polymorphism
        System.out.println(getName() + " barks");
    }}
public class OOPDemo {public static void main(String[] args) {
        Dog d = new Dog();
        d.setName("Tommy");
        d.sound();
    }}