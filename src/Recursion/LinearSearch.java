package Recursion;

import java.util.ArrayList;

public class LinearSearch {
    // O(n) - worst
    // O(1) - best - first
    // O(n/2) - average
    // iterative or recursive

    // static method - class method
    // space complexity - O(n)
    static int LinearSearch(int arr[], int element, int ptr){
        // base condition
        if(ptr == arr.length){
            return -1;
        }

        if (arr[ptr] == element){
            return ptr;
        }
        return LinearSearch(arr, element, ptr + 1);
    }
    static ArrayList<Integer> allIndexes(int arr[], int element, int ptr, ArrayList<Integer> al){
        // base condition
        if(ptr == arr.length && al.isEmpty()){
            al.add(-1);
            return al;
        }else if(ptr == arr.length){
            return al;
        }

        if (arr[ptr] == element){
            al.add(ptr);

        }
        return allIndexes(arr, element, ptr + 1, al);
    }


    static boolean checkPresent(int arr[], int ele, int ptr){
        // base condition
        if(ptr == arr.length){
            return false;
        }

        return (ele == arr[ptr]) || checkPresent(arr, ele, ptr + 1);
    }





    public static void main(String[] args) {
        int arr[] = {3,2,1,18,9};
        int target = 10;
        System.out.println(LinearSearch(arr,target,0));
        System.out.println(checkPresent(arr,target,0));
        System.out.println("Print all occurences of 8: ");
        int arr2[] = {2,3,1,4,4,5};

        System.out.println(allIndexes(arr2, 8,0,new ArrayList<>()));
        // new ArrayList<>() - creates a new arraylist object

    }
}
