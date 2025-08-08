package Recursion;

public class RevNumWithoutStr {

    public static void main(String[] args) {

        int val = revnum(0, 1234);
        System.out.println(val);
    }

    static int revnum(int sum, int N){
        if (N == 0){
            return sum;
        }

        sum = (sum * 10) + (N%10);
        return revnum(sum, N/10);
    }
}
