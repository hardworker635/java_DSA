package Recursion;

public class PatternRecursion {
    public static void main(String[] args) {
        printPattern(10);
        Pattern(4);


    }
    // iteration within recursion - two functions?
    static void printPattern(int N){
        // base condition
        if (N == 0){
            return;
        }

        for(int i = 0; i < N; i++){
            System.out.print("*");
        }
        System.out.println();
        printPattern(N - 1);
    }

    // recursion within recursion
    static void Pattern(int N){
        // base condition
        if (N == 0){
            return;
        }
        miniStep(N);
        System.out.println();
        printPattern(N - 1);
    }
    static void miniStep(int N){
        if (N == 0){
            return;
        }
        System.out.print("*");
        miniStep(N - 1);
    }

}
