package Recursion;

public class NumbersExample {
    // class names are always capitalized.

    public static void main(String args[]){
        printNumbers(num);
    }
    static int num = 1;
    // write a function that takes in a number and prints it
    static void printNumbers(int input){
        if (input > 5){
            return;
        }

        System.out.println(input); // task achieved

        printNumbers(input + 1); // recursive call
    }
}
