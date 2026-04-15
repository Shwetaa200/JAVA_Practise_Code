// Find the largest element in an array

import java.util.*;
class Array3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the elements:"+ " ");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int largest = arr[0];

    for(int i = 1; i < n; i++){
        if(arr[i] > largest){
            largest = arr[i];
        }
    }       
     System.out.println("Largest number in an array:" + largest);
    }
}