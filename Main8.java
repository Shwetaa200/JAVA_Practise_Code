// Create an interface Animal and implement it in Dog class.

import java.util.*;

interface Animal{
     void sound();
     void eat();
}
class Dog implements Animal{

    public void sound(){
        System.out.println("Dog Barks");
    }

    public void eat(){
        System.out.println("Dog is Eating");
    }
}

public class Main8{
    public static void main(String[] args){
        Dog d = new Dog();
        d.sound();
        d.eat();
    }
}