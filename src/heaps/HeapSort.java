package heaps;

import java.util.*;

public class HeapSort {

    static ArrayList<Integer> creationOfHeapFromArray(int arr[]){
        ArrayList<Integer> heap = new ArrayList<>();
        heap.add(Integer.MAX_VALUE);
        for(int i = 0; i < arr.length; i++){
            heap.add(arr[i]);
        }
        return heap;
    }

    static ArrayList<Integer> buildMaxHeap(ArrayList<Integer> al,  int arrSize){ // arrSize = al.size() - 1

        for(int i = arrSize/2; i >= 1; i--){
            maxHeapify(i,al,arrSize);
        }
        return al;

    }
    static void maxHeapify(int i, ArrayList<Integer> preHeap, int arrSize){

        while(i * 2 < arrSize + 1){
            int parent = preHeap.get(i);
            int leftChild = i * 2;
            int rightChild = i * 2 + 1;
            int largest = leftChild;

            // compare right and left child
            if(rightChild < arrSize + 1 && preHeap.get(rightChild) > preHeap.get(leftChild)){
                largest = rightChild;
            }

            // swap condition
            if(parent < preHeap.get(largest)){
                int temp = preHeap.get(i);
                preHeap.set(i,preHeap.get(largest));
                preHeap.set(largest,temp);
            }else{
                break;
            }

            i = largest;
        }

    }

    // heapsort - sort existing arraylist in ascending
    // swap the root element and last element (start moving from last element)
    // heapify on all elements but last
    static ArrayList<Integer> actualHeapSort(ArrayList<Integer> heap){
        int pointer = heap.size() - 1;
        int unsortedSize = heap.size() - 1;

        while (unsortedSize > 1){ // try
            // swap
            int temp = heap.get(1);
            heap.set(1,heap.get(pointer));
            heap.set(pointer,temp);

            unsortedSize = unsortedSize - 1; // after swap
            buildMaxHeap(heap,unsortedSize);
            pointer = pointer - 1;
        }
        return heap;
    }

    public static void main(String[] args) {
        int arr[] = {2,4,10,5,15,3};
        ArrayList<Integer> preHeap = creationOfHeapFromArray(arr);
        ArrayList<Integer> heap = buildMaxHeap(preHeap,preHeap.size() - 1);
        System.out.println(heap);
        ArrayList<Integer> sortedarr = actualHeapSort(heap);
        System.out.println(sortedarr);
    }












}
