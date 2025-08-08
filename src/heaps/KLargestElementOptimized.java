package heaps;

import java.util.PriorityQueue;

public class KLargestElementOptimized {

    // kth largest - min heap
    // kth smallest - max heap

    static int findKLargest(int arr[], int k){
        // step 1 create a heap
        PriorityQueue<Integer> heap = new PriorityQueue<>(); // min heap

        // add first k elements to the priority queue
        for(int i = 0; i < k; i++){
            heap.add(arr[i]);
        }
        for(int i = k; i < arr.length; i++){
            if(arr[i] > heap.peek()){
                heap.poll();
                heap.add(arr[i]);
            }
        }

        return heap.peek();

    }

    public static void main(String[] args) {
        int nums[] = {3,4};
        System.out.println(findKLargest(nums,2));
    }


}
