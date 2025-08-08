package HashSets;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class UnionOfTwoUnsortedArr {
    // brute force approach - sort the two arrays
    // use two pointer approach used in merge sort to get elements from the array into another arraylist

    static int unionUsingSorting(int arr1[], int arr2[]){
        // sort both arrays
        Arrays.sort(arr1); // size n
        Arrays.sort(arr2); // size m
        // time complexity - O(n logn ) + O(m logm)

        // Create an arraylist or array of size (n + m)
        ArrayList<Integer> al = new ArrayList<>();

        return 0;
    }

}
