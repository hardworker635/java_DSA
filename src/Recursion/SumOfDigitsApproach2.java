package Recursion;

public class SumOfDigitsApproach2 {

    public static void main(String[] args) {
        int sum = sumDig(1342);
        System.out.println(sum);

    }
    // reverse return values within a stack

    static int sumDig(int n){
        //  base condition
        if (n == 0){
            return 0;
        }
        return (n%10) + sumDig(n/10);
    }
}
