package HashSets;

import java.util.HashSet;

public class DistinctElementsInArr {
    // brute force approach - two for loops - time complexity - O(n squared)
    // optimal approach add all elements in set
    static int countDistinct(int arr[]){
        HashSet<Integer> hs = new HashSet<>();
        for(int i = 0; i < arr.length; i++){
            hs.add(arr[i]);
        }
        return hs.size();
    }

    public static void main(String[] args) {
        int arr[] = {5,10,5,4,5,10};
        int dis = countDistinct(arr);
        System.out.println(dis);
    }
}
