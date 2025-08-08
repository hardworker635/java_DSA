package Recursion;

import java.util.ArrayList;
public class ArrayListInFunctionBody {


    public static void main(String[] args) {
        int temp[] = {1,2,3,4,4,5,4,8,4,1};
        ArrayList<Integer> result = findAllIndices(temp, 4, 0);
        System.out.println(result);

    }
    static ArrayList<Integer> findAllIndices(int arr[], int target, int ptr){
        ArrayList<Integer> al = new ArrayList<>();
        if(ptr ==  arr.length){
            return al;
        }
        if(target == arr[ptr]){
            al.add(ptr);
        }
        ArrayList<Integer> ans = findAllIndices(arr,target,ptr + 1);
        al.addAll(ans);
        return al;


    }




}
