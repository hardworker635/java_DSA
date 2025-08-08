package Recursion;

public class Main {
    public static void main(String[] args) {

        message();
        Main obj = new Main();
        obj.end_greeting();
    }
    // static functions belong to the entire class

    static int count = 0;
    static void message(){
        if (count >= 5){
            return;
        }
        System.out.println("Hello World");
        count = count + 1;
        message();
        System.out.println("red " + count);
    }
    void end_greeting(){
        System.out.println("Bye");
    }
    // instance method

}