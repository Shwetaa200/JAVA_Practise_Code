// Use super to access parent class constructor and methods.

import java.util.*;

class Person1{

    String name;

    Person1(String name){
        this.name = name; 
        System.out.println("Parent Constructor called");
    }

    void show(){
        System.out.println("Name:" + name);
    }
}

class Stud extends Person1{
    int ID;

    Stud(String name,int ID){
        super(name);
        this.ID =ID;
        System.out.println("Child Constructor Called");
    }

    void display(){
        super.show(); //calling parent method

        System.out.println("ID:"+ ID);
    }
}

public class Main14{
    public static void main(String[] args){

        Stud s1 = new Stud("Shweta", 101);
        s1.display();
    }
}