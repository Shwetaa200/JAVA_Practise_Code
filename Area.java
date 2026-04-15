// Write a program to overload a method to calculate area of circle, rectangle, and triangle.

import java.util.*;

class Area{

    double area(double a){
        return 3.14*a*a;
    }

    int area(int a,int b){
        return a*b;
   }

   double area(double a, double b){
        return 0.5*a*b;
   }

   public static void main(String[] args){
        Area a1 = new Area();

        System.out.println("Area of Circle:" + a1.area(10));
        System.out.println("Area of Rectangle:" + a1.area(20,30));
        System.out.println("Area of Triangle:" + a1.area(10,40));
   }
}