// Superclass (Parent Class)
class Animal {
    // Fields
    String name;

    // Constructor
    public Animal(String name) {
        this.name = name;
    }

    // Method
    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

// Subclass (Child Class)
class Dog extends Animal {
    // Additional field
    String breed;

    // Constructor
    public Dog(String name, String breed) {
        super(name); // Call the superclass constructor
        this.breed = breed;
    }

    // Additional method
    public void bark() {
        System.out.println(name + " is barking.");
    }
}

// Main Class to test inheritance
public class InheritanceExample {
    public static void main(String[] args) {
        // Create an object of the subclass
        Dog myDog = new Dog("Buddy", "Golden Retriever");

        // Access methods and fields from the superclass
        myDog.eat();
        myDog.sleep();

        // Access methods and fields from the subclass
        myDog.bark();
        System.out.println("Breed: " + myDog.breed);
    }
}