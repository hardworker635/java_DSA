package Recursion;

public class RevNum {
    public static void main(String[] args) {
        System.out.println(rev("",129));
    }
    static String rev(String s, int N){
        if(N == 0){

            return s;
        }

        return rev(s + String.valueOf(N%10), N/10);
    }
}
