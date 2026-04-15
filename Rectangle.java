// Create a class Rectangle with methods to calculate area and perimeter.

import java.util.*;

class Rectangle{
    int l;
    int b;
    Rectangle(int l,int b){
        this.l = l;
        this.b = b;
    } 
    public void area(){
        int area1 = l*b;
        System.out.println("Area of Rectangle:" + area1);
    }
    public void perimeter(){
        int perimeter1 = 2*(l+b);
        System.out.println("Perimeter of Rectangle:" + perimeter1); 
    }
    public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter Length:");
            int l = sc.nextInt();
            System.out.print("Enter Breadth:");
            int b = sc.nextInt();

        Rectangle r1 = new Rectangle(l,b);
        r1.area();
        r1.perimeter();
    }
}