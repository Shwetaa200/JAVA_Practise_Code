// Create an abstract class Shape with abstract method draw().

import java.util.*;

abstract class Shape{

    abstract void draw();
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

public class Main5{

    public static void main(String[] args){
        Shape s1 = new circle();
        Shape s2 = new Rectangle();
        s1.draw();
        s2.draw();
    }
}