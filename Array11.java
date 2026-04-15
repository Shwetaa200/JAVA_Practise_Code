// Maximum product of an array

import java.util.*;
class Array11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of element:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elemets:");

        for(int i=0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        int maxprod = arr[0];

        for(int i =0;i<n;i++){
            int prod =1;

            for(int j = i; j<n;j++){
                prod*=arr[j];
                if(prod>maxprod){
                    maxprod=prod;
                }
            }
        }
        System.out.println("Maximum Product of an array:"+ maxprod);
    }
}