package Recursion;

public class ProdDigits {

    public static void main(String[] args) {
        int ans =  prod(83042);
        System.out.println(ans);

    }
    static int prod(int N){
        //base case
        if(N/10 == 0){
            return N;
        }

        return (N%10) * prod(N/10);
    }
}
