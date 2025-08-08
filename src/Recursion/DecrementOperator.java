package Recursion;

public class DecrementOperator {
    public static void main(String[] args) {

    }
    static void printval(int N){
        if (N == 0){ // base condition is never being reached - infinite loop
            return;
        }
        System.out.println(N);
        printval(N--);
    }
}
