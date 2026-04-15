// Find the smallest number in an array

import java.util.*;
class Array2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of an array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int smallest = arr[0];

        for(int x :arr){
            if(x<smallest){
                smallest = x;
            }
        }
        System.out.println("Smallest Element in an array:" + smallest);
    }
}