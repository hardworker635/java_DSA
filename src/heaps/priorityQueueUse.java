package heaps;

import java.util.Collections;
import java.util.PriorityQueue;

public class priorityQueueUse {

    public static void main(String[] args) {
        // use the priority queue in the collection framework which is implemented by heap data structure

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        // priority queue in java is min heap by default - retrieves the minimum element - root is min
        int arr[] = {5,2,10};
        for(int i = 0; i < arr.length; i++){
            pq.add(-arr[i]);
        }

        while(pq.isEmpty() == false){
            int ele = -pq.poll();
            System.out.println(ele);
        }
        // to use this for max heap
        // HACK
        // pass data  with negative symbol and retrieve it again with negative
        // in negative numbers - order is reversed = add a negative sign

        PriorityQueue<Integer> pq1 = new PriorityQueue<>(Collections.reverseOrder());
        // the comparator Collections.reverseOrder - creates a maxHeap

        pq1.add(9);
        pq1.add(35);
        pq1.add(3);

        while (pq1.isEmpty() == false){
            int element = pq1.poll();
            System.out.print(element  + " ");
        }


    }
}
