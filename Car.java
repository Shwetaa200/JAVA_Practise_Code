// Write a Java program to create a Car class and print details using objects.

import java.util.*;

class Car
{
    String name;
    int numberplate;
    int price;
    String Brand;

    Car(String n,int num,int p,String b){
        name = n;
        numberplate=num;
        price=p;
        Brand=b;
    }
    public void display(){
        System.out.println("Name of the Car:" + name);
        System.out.println("NumberPlate:" + numberplate);
        System.out.println("Price of Car:" + price);
        System.out.println("Brand of the Car:" + Brand);
    }
    public static void main(String[] args){
        Car c1 = new Car("Honda",2341,300000,"A+");
        c1.display();
    }
}