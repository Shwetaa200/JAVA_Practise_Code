// Write a program using final method and final class.

// Parent class
class Animal {

    // Final method (cannot be overridden)
    final void show() {
        System.out.println("This is a final method in Animal class");
    }
}

// Child class
class Dog extends Animal {

    // ❌ This will cause error if uncommented
    // void show() {
    //     System.out.println("Trying to override final method");
    // }
}

// Final class (cannot be inherited)
final class Vehicle {
    void display() {
        System.out.println("This is a final class");
    }
}

// ❌ This will cause error
// class Car extends Vehicle {
// }

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.show();  // calling final method

        Vehicle v = new Vehicle();
        v.display();
    }
}