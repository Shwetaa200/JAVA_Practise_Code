// remove duplicated from unsorted array
import java.util.*;
class Array9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        HashSet<Integer>set = new HashSet<>();

        for(int x : arr){
            set.add(x);
        }
        System.out.println("Unique elements from an array:" + set);

    }
}