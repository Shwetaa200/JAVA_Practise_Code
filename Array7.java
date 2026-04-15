// Average of all elements in an array

import java.util.*;
class Array7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int sum=0;
        int avg=0;

        for(int x : arr){
            sum+=x;
            avg = sum/n;
        }
        System.out.println("The sum of all elements in an array:" + sum);
        System.out.println("Average:" + avg);
    }
}