// Find all repeating elements in an array

import java.util.*;
class Array10{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> ar = new ArrayList<>();
        int cnt = 0;

        for(int i= 0; i<n;i++){
            for(int j = i+1; j<n; j++){
                if(arr[i] == arr[j]){
                    ar.add(arr[i]);
                    cnt+=1;
                }
            }

        }
        System.out.println("The repeating element in an array:" + ar);
        System.out.println("The number of elements repeated in an array:" + cnt);

    }
}