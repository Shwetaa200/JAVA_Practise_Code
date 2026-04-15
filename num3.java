// Prime number code

import java.util.*;
class num3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int num = sc.nextInt();
        boolean isPrime = true;
        if(num <=1){
            System.out.println("Number is not prime!");
        }
        else{
            for(int i = 2; i<=num/2;i++){
                if(num%i==0){
                    isPrime = false;
                    break;
                }
            }
        }

        if(isPrime){
            System.out.println(num +" is a prime number");
        }
        else{
            System.out.println(num +" is not a prime number");
        }
    }
}