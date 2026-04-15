// Demonstrate partial abstraction using abstract class.

import java.util.*;

abstract class Shape{

    abstract void draw();

    void display(){
        System.out.println("Information of Shape");
    }
}

class circle extends Shape{
    void draw(){
        System.out.println("Drawing a Circle!");
    }
}

class Rectangle extends Shape{
    void draw(){
        System.out.println("Drawing a Rectangle");
    }
}

public class Main7{

    public static void main(String[] args){
        Shape s1 = new circle();
        Shape s2 = new Rectangle();
        s1.display();
        s1.draw();
        s2.draw();
        
    }
}