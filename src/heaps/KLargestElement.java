package heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class KLargestElement {
    // given an array print the kth largest element in the array

    // time complexity - O(n logn)

    static int printKLargestElement(int k, int arr[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        // for max heap
        int req = 0;

        for(int i = 0; i < arr.length; i++){
            pq.add(arr[i]);
        }

        for(int i = 1; i <= k; i++){
            if(i == k){
                req = pq.peek();
            }
            pq.poll();
        }
        return req;

    }
}
