// Write a program using abstract class Vehicle with subclasses Car and Bike.
import java.util.*;

abstract class Vehicle{

    abstract void color();
}

class Car extends Vehicle{
    void color(){
        System.out.println("Every car has color");
    }
}

class Bike extends Vehicle{
    void color(){
            System.out.println("Every Bike has color");
        }
 }


public class Main6{
    public static void main(String[] args){
        Vehicle v1 = new Car();
        v1.color();
        Vehicle v2 = new Bike();
        v2.color();
    }
}