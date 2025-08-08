package heaps;

import java.util.ArrayList;
import java.util.Collections;
import java.util.PriorityQueue;

// time complexity - O(n logn for every findMedian function)

public class MedianFinderOptimized {
    ArrayList<Integer> store;

    MedianFinderOptimized(){
        this.store = new ArrayList<>();
    }
    public void addNum(int num){
        store.add(num);
    }
    public double findMedian(){
        double median = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int pqSize = store.size()/2 + 1;
        for(int i = 0; i < pqSize; i++){
            pq.add(this.store.get(i));
        }
        for(int i = pqSize; i < store.size(); i++){
            if (store.get(i) < pq.peek()){
                pq.poll();
                pq.add(store.get(i));
            }
        }
        if(store.size() % 2 == 0){
            int first = pq.poll();
            int sec = pq.poll();
            median = (first + sec)/2.0;
        }else{
            median = pq.poll();
        }
        return median;
    }

    public static void main(String[] args) {
        MedianFinderOptimized obj = new MedianFinderOptimized();
        obj.addNum(1);
        obj.addNum(2);
        System.out.println(obj.findMedian());
        obj.addNum(3);
        System.out.println(obj.findMedian());;
    }
}
