package Recursion;

public class RemoveLettersRecursion {

    public static void main(String[] args) {
        System.out.println(removeA("rainday","",0));
        System.out.println(removeLetter("rainday",0));

    }
    static String removeLetter(String s1, int ptr){
        String s2 = "";
        // base condition
        if(ptr == s1.length()){
            return s2;
        }


        if(s1.charAt(ptr) != 'a'){
            s2 = s2 + s1.charAt(ptr);
        }
        return s2 + removeLetter(s1, ptr + 1);



    }






    static String removeA(String s1, String s2, int ptr){
        // baccad - s1
        // base case
        if (ptr == s1.length()){
            return s2;
        }


        if(s1.charAt(ptr) != 'a'){ // two characters can be compared using == (ascii value)
            return removeA(s1,s2 + s1.charAt(ptr), ptr + 1);
            // you can concatenate string and character in java
        }
        return removeA(s1,s2,ptr + 1);

        // alternate solution - utilization of String Builder (mutable)
        // new var = old var modified


    }
}
