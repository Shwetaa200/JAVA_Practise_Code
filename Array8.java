import java.util.*;

class Array8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.print("Enter the elements (sorted): ");
        for (int k = 0; k < n; k++) {
            arr[k] = sc.nextInt();
        }

        if (n == 0) {
            System.out.println("Array is empty");
            return;
        }

        int i = 0;

        for (int j = 1; j < n; j++) {
            if (arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }

        int newLength = i + 1;

        // Print result
        System.out.println("Array after removing duplicates:");
        for (int k = 0; k < newLength; k++) {
            System.out.print(arr[k] + " ");
        }

        System.out.println("\nNew length: " + newLength);
    }
}