package Recursion;

public class BinarySearch {

    public static void main(String args[]){

        int myArr[] = {1,3,7,9,11};
        int value = binarySearch(myArr,0,myArr.length - 1,1 );
        System.out.println(value);


    }
    static int binarySearch(int arr[], int lower, int upper, int element){
        if(lower > upper){ // first base condition - element not found
            return -1;
        }
        int mid = (lower + upper)/2; // division of two int in java = int

        if(element == arr[mid]){
            return mid;
        }
        if(element < arr[mid]){
            return binarySearch(arr,lower,mid - 1, element);
        }
        return binarySearch(arr,mid + 1, upper, element);
    }
}
