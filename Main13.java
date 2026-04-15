// Demonstrate use of final keyword in inheritance.

// Parent class
class Animal {

    // Final method
    final void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Child class
class Dog extends Animal {

    // ❌ Cannot override final method
    // void sound() {
    //     System.out.println("Dog is barking");
    // }
}

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sound();  // calling parent class final method
    }
}