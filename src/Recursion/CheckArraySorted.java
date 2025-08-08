package Recursion;

public class CheckArraySorted {

    public static void main(String[] args) {

        int arr[] = {3, 4, 7, 8, 11};
        System.out.println(checkSorted(arr,0));

    }
    static boolean checkSorted(int arr[], int ptr){
        // base condition
        // java - boolean - true/false
        if(ptr == arr.length - 1){
            return true;
        }
        return (arr[ptr] <= arr[ptr + 1]) && checkSorted(arr, ptr + 1);
    }
}
