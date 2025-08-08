package heaps;

import java.util.PriorityQueue;

public class ConnectNRopesWithMinCost {
    // this question uses greedy approach to find two ropes with min length and connects them
    // cost of connecting two ropes = sum of lengths of two ropes

    // time complexity - O(n logn)
    static int returnMinCostNRopes(int arr[]){
        PriorityQueue<Integer> pq = new PriorityQueue<>(); // min cost - min Heap
        for(int i = 0; i < arr.length; i++){
            pq.add(arr[i]);
        }
        int minCost = 0;
        while(pq.size() > 1){
            int first = pq.poll();
            int sec = pq.poll();
            int sum = first + sec;
            minCost = minCost + sum;
            pq.add(sum);
        }
        return minCost;
    }

    public static void main(String[] args) {
        int arr[] = {4};
        System.out.println(returnMinCostNRopes(arr));
    }
}
