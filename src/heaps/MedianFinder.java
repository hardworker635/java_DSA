package heaps;

import java.util.ArrayList;

// this approach sorts the array for every inserted element
// time complexity O(n * nlogn) - O(n^2)
// space complexity -  O(n)

public class MedianFinder {

    // a stream of elements added into an arraylist

    ArrayList<Integer> stream;

    // constructor
    MedianFinder(){
        this.stream = new ArrayList<>(); // initialized the array
    }

    public void addNum(int num){
        this.stream.add(num);
    }

    public double findMedian(){
        // brute force approach - sort  the array and find median
        this.stream.sort(null); // sorts the array - with null comparator - O(n logn)
        double median = 0;
        if(stream.size()%2 == 0){
            int mid1 = (stream.size() - 1)/2; // -0(1)
            int mid2 = (stream.size())/2; // 0(1)

            median = (this.stream.get(mid1) + this.stream.get(mid2))/2.0; // to convert to double

        }else{
            median = this.stream.get(stream.size()/2);
        }
        return median;

    }

    public static void main(String[] args) {
        MedianFinder obj = new MedianFinder();
        obj.addNum(1);
        obj.addNum(2);
        double val = obj.findMedian();
        System.out.println(val);
        obj.addNum(3);
        System.out.println(obj.findMedian());

    }


}
