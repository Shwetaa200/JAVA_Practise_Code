// Number is palindrome or not

import java.util.*;
class num2{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        int temp = num;
        int digit_sum =0;

        while(temp > 0){
            digit_sum +=temp%10;
            temp/=10;
        }
        System.out.println("Sum of digits:" + digit_sum);

        int original = digit_sum;
        int reverse =0;

        while(digit_sum > 0){
            reverse=reverse*10+digit_sum%10;
        }

        if(original == reverse){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }

    }
}