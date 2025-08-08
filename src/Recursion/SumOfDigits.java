package Recursion;

public class SumOfDigits {
    // Given a number N - find the sum of its digits
    public static void main(String args[]){

        int answer = sumDigits(0,1342);
        System.out.println(answer);


    }
    static int sumDigits(int sum, int N){

        // base condition
        if (N == 0){
            return sum;
        }
        int last = N % 10;
        return sumDigits(sum + last, N/10);

    }
}
