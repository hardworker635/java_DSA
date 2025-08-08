package Recursion;

public class KunalFib {

    public static void main(String args[]){

        int value = fibnac(6);
        System.out.println(value);


    }
    static int fibnac(int n){
        // base condition
        if(n == 0 | n == 1){
            return n;
        }

        return fibnac(n - 1) + fibnac(n - 2);
    }
}
