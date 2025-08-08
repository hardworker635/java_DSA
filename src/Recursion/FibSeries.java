package Recursion;

import java.util.Scanner;
public class FibSeries {

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int userInput = sc.nextInt();

        int value = fib(userInput);
        System.out.println(value);



    }

    static int a = 0;
    static int b = 1;

    static int count = 2;
    static int fib(int n){

        // edge cases
        if(n == 1){
            return 0;
        }else if(n == 2){
            return 1;
        }
        // task
        int temp = b;
        b = a + b;
        a = temp;

        count = count + 1;

        // base condition

        if(count == n){
            return b;
        }
        return fib(n);


    }
}
