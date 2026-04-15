// Create a class with multiple add() methods for different parameters.
// Method Overloaing
import java.util.*;

class Addition{

    int add(int a,int b){
        return a+b;
    }

    int add(int a,int b,int c){
        return a+b+c;
    }

    double add(double a,double b){
        return a+b;
    }

    double add(int a,double b){
        return a+b;
    }

    public static void main(String[] args){

        Addition a = new Addition();
        System.out.println("Addition of 2 numbers:" + a.add(10,20));
        System.out.println("Addition of 3 numbers:" + a.add(10,20,30));
        System.out.println("Addition of double 2 numbers:" + a.add(25.43,23.12));
        System.out.println("Addition of  double and integer:" + a.add(10,20.23));
    }
}