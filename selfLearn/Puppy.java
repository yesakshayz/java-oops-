

// Write a Java program to demonstrate the concept of simple inheritance.

class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is Barking");
    } 

}

public class Puppy {
public static void main(String[] args) {

    Dog d = new Dog();
    
        d.eat();
        d.bark();

        }
}

