// Create a superclass Shape and override method in Circle and Rectangle.

import java.util.*;

class Shape{
    void draw(){
        System.out.println("Drawing a Shape");
    }
}

class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a Rectangle");
    }
}

public class Main2{
    public static void main(String[] args){

        Shape s1 = new Circle();
        Shape s2 = new Rectangle();

        s1.draw();
        s2.draw();
    }
}
