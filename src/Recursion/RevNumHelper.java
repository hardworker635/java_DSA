package Recursion;

public class RevNumHelper {

    public static void main(String[] args) {
        int num = 1345;
        helper(num);
        System.out.println(rev(num, digits - 1));

    }
    // finds number of digits of number

    static int digits = 0;
    static void helper(int N){
        if(N == 0){
            return;
        }
        digits = digits + 1;
        helper(N/10);
    }
    static int helper2(int N) {


        int digits2 = (int) (Math.log10(N)) + 1;
        return digits2;

    }

    static int rev( int N, int dig){
        // base condition
        if(N == 0){
            return 0;
        }

        return (((N%10) * (int)Math.pow( 10,dig)) + rev(N/10, dig - 1));
    }
}
