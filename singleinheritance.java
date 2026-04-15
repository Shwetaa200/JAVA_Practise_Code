// Write a program to demonstrate single inheritance using a Vehicle class.

class Vehicle {
    String name;
    int ID;

    // Constructor
    Vehicle(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }

    public void display() {
        System.out.println("*******************Information of Vehicle**********************");
    }
}

class Car extends Vehicle {

    // Constructor using super keyword
    Car(String name, int ID) {
        super(name, ID);
    }

    // Overriding display method
    public void display() {
        super.display();
        System.out.println("Name of Car: " + name);
        System.out.println("ID of Car: " + ID);
    }
}

public class singleinheritance {
    public static void main(String[] args) {
        Car c1 = new Car("Bolero", 11234);
        c1.display();
    }
}