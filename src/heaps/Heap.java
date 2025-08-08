package heaps;

import java.util.*;
public class Heap {

    static ArrayList<Integer> createHeap(){
        ArrayList<Integer> myHeap = new ArrayList<>();
        myHeap.add(Integer.MAX_VALUE); // index 0 is -1 (root element has no parent nodes)
        return myHeap;
    }

    // insert into maxheap
    static void insertIntoMaxHeap(ArrayList<Integer> al, int element){
         al.add(element);
         int eleIndex = al.size() - 1;
         while(eleIndex > 1 && (al.get(eleIndex/2) < al.get(eleIndex))){

             // swap
             int temp = al.get(eleIndex/2);
             al.set(eleIndex/2,al.get(eleIndex));
             al.set(eleIndex,temp);


             eleIndex = eleIndex/2;
         }
    }

    // return top element
    static int returnPriorityMaxHeap(ArrayList<Integer> al){
        if(al.size() == 1){
            return -1; // heap is empty
        }
        return al.get(1);
    }


    // deletion of element is from root element
    static int delMaxHeap(ArrayList<Integer> heap){
        // check if heap is empty
        if(heap.size() == 1){
            return -1;
        }

        int element = heap.get(1); // element to be returned is at index 1
        heap.set(1,heap.get(heap.size() - 1)); // move last element to index 1
        heap.remove(heap.size() - 1); // removes the last element

        int i = 1;
        // Heapify down - log n
        while(i * 2 < heap.size()){

            int leftChild = i * 2;
            int rightChild = i * 2 + 1;
            int parent = heap.get(i);
            int largest = leftChild; // initialization

            if(rightChild < heap.size()) { // check if right child exists
                // find largest
                if (heap.get(leftChild) < heap.get(rightChild)) { // find largest of two children
                    largest = rightChild;
                }
            }

            // check condition for swapping
            if (parent < heap.get(largest)) {
                int temp = heap.get(i);
                heap.set(i, heap.get(largest));
                heap.set(largest, temp);
            } else { // if current node is largest - stop heapify process
                break;
            }

            i = largest;

        }
        return element;

    }
    // given an arraylist - return an arraylist - signifying a max heaps.Heap
    // can also be done with recursion
    static ArrayList<Integer> buildHeap(ArrayList<Integer> heap){
        int start = (heap.size() - 1)/2;
        for(int i = start; i >= 1; i--){
            heapify(i,heap);
        }
        return heap;
    }
    static void heapify(int index, ArrayList<Integer> heap){

        while(index * 2 < heap.size()){

            int parent = heap.get(index);
            int leftChild = index * 2;
            int rightChild = index * 2 + 1;
            int largest = leftChild;

            // compare left and right child
            if(rightChild < heap.size() && (heap.get(rightChild) > heap.get(leftChild))){
                    largest = rightChild;

            }

            // swap condition and swap
            if(parent < heap.get(largest)){
                int temp = heap.get(index);
                heap.set(index,heap.get(largest));
                heap.set(largest,temp);
            }else{
                break;
            }
            index = largest;// reinitialize to child index

        }


    }

    // perform heap sort by simply performing heapify and then deleting each top element and adding it to new array
    static ArrayList<Integer> heapSort(ArrayList<Integer> heap){
        ArrayList<Integer> newHeap = buildHeap(heap);
        System.out.println(newHeap);
        ArrayList<Integer> sortedArr = new ArrayList<>();

        int N = newHeap.size(); // to ensure heap size value is not dynamic

        for(int i = 1; i < N; i++){
            int ele = delMaxHeap(newHeap);
            sortedArr.add(ele);
        }
        return sortedArr;
    }


    public static void main(String[] args) {
//        ArrayList<Integer> myHeap = createHeap();
//        int arr[] = {50,30,40,10,5,20,15,60,45};
//        for(int i = 0; i < arr.length; i++){
//            insertIntoMaxHeap(myHeap,arr[i]);
//        }
//        System.out.println(myHeap);
//
//        int removed = delMaxHeap(myHeap);
//        System.out.println(removed);
//        System.out.println(myHeap);
//
//        // created a heap
//        ArrayList<Integer> myHeap2 = createHeap();
//
//        // insertion of elements
//        int arr2[] = {7,6,3,2,5,4,8};
//        // process of adding elements by inserting one by one =
//        // time complexity - O(n logn) = for n elements - we perform the logn operation
//        for(int i = 0; i < arr2.length; i++){
//            insertIntoMaxHeap(myHeap2, arr2[i]);
//
//        }
//        System.out.println(myHeap2);

//        int array[] = {19,11,16,40,25,7};
//        ArrayList<Integer> myarr = createHeap();
//        for(int i = 0 ; i < array.length; i++){
//            myarr.add(array[i]);
//        }
//        ArrayList<Integer> myHeap3 = buildHeap(myarr);
//        System.out.println(myHeap3);

          int array22[] = {60,50,30,40,10,15};
          ArrayList<Integer> mydummyarr = createHeap();
          for(int i = 0; i < array22.length; i++){
              mydummyarr.add(array22[i]);
          }

          ArrayList<Integer> sortedHeap = heapSort(mydummyarr);
          System.out.println(sortedHeap);




    }

}
