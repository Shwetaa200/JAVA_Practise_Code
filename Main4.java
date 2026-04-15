// use super keyword to overriden
import java.util.*;
class Animal {

    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        super.sound(); // calling parent class method
        System.out.println("Dog is barking");
    }
}

public class Main4 {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sound();
    }
}