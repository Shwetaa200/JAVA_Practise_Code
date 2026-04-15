// Write a program showing both method overloading and overriding.

import java.util.*;

class Animal{

    void sound(){
        System.out.println("Every animal has voice");
    }
}

class Dog extends Animal{

    @Override
    void sound(){
        System.out.println("Dog barks");
    }

    void sound(String type){
        System.out.println("Dog Barks" + type);
    }
}

public class Main11{
    public static void main(String[] args){
        Dog d = new Dog();
        d.sound(); //Method overiding
        d.sound("loudly"); // Method Overloading
    }
}