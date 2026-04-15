import java.util.*;
class Array1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter the elements:");
        for(int i =0; i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the targeted sum");
        int target = sc.nextInt();
        System.out.println("Subarrays with sum:" + target);


        for(int i = 0; i<n;i++){
            int cursum = 0;

            for(int j =0; j<n;j++){
                cursum+=arr[j];

                if(cursum==target){
                    for(int k=i;k<j;k++){
                    System.out.println(arr[k] + " ");
                    }
                }
            }
        }
    }
}