// Create a class Animal and extend it with Dog and Cat classes.

class Animal {
    public void eat() {
        System.out.println("Every Animal is Eating");
    }
}

// Dog class extending Animal
class Dog extends Animal {
    public void sound() {
        System.out.println("Barks!");
    }
}

// Cat class extending Animal
class Cat extends Animal {
    public void sound() {
        System.out.println("Meow-Meow");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();

        d.eat();
        d.sound();

        c.eat();
        c.sound();
    }
}