package Recursion;

public class CountZeros {
    public static void main(String[] args) {

        System.out.println(count(0,30004));

    }

    static int count(int c, int N){
        // base condition
        if (N == 0){
            return c;
        }
        int r = N%10;
        if(r == 0){
            return count(c + 1, N/10);
        }
        return count(c,N/10);
    }
}
