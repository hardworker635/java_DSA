package heaps;

// this is the most optimized approach to find the median in a stream of numbers (constantly incoming)
// works for all test cases
import java.util.Collections;
import java.util.PriorityQueue;

public class MedianFinderFullyOptimized {

    PriorityQueue<Integer> maxHeap;
    PriorityQueue<Integer> minHeap;
    double median;  // initialize

    MedianFinderFullyOptimized(){
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        minHeap = new PriorityQueue<>(); // default behavior of priority queue is min heap
    }
    // to add one number - O(log n)  0 insertion operation
    public void addNum(int num) {

        // where to add
        if(maxHeap.size() == 0 && minHeap.size() == 0){
            maxHeap.add(num);
            median = maxHeap.peek();
        }
        else if(num <= median){
            maxHeap.add(num);
        }else if(num > median){
            minHeap.add(num);
        }
        // balance out
        if(minHeap.size() - maxHeap.size() == 1){
            int minEle = minHeap.poll();
            maxHeap.add(minEle);
          //  median = maxHeap.peek();
        }else if(maxHeap.size() - minHeap.size() == 2){
            int maxEle = maxHeap.poll();
            minHeap.add(maxEle);
        }

        // calculate median
        if(minHeap.size() == maxHeap.size() && minHeap.size() != 0) {
            median = (maxHeap.peek() + minHeap.peek())/2.0;
        }else if(maxHeap.size() > minHeap.size()){
            median = maxHeap.peek();
        }

    }
    // O(1)
    public double findMedian() {
        return median;
    }

    public static void main(String[] args) {
        MedianFinderFullyOptimized obj = new MedianFinderFullyOptimized();
        obj.addNum(3);
        obj.addNum(1);
        obj.addNum(2);
        obj.addNum(7);
        System.out.println(obj.findMedian());
    }
}
