// Write a program to demonstrate method overriding using Animal and Dog.

import java.util.*;
class Animal{

    void sound(){
        System.out.println("Every animal has Sound");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog is Barking");
    }
}

public class Main3{

    public static void main(String[] args){
    Animal a1 = new Dog();

    a1.sound();
    }
}