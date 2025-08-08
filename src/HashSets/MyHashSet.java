package HashSets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

public class MyHashSet {

    public static void main(String[] args) {
        HashSet<Integer> myset = new HashSet<>();

        // Insert
        myset.add(12);
        myset.add(24);
        myset.add(32);
        myset.add(24);
        System.out.println(myset);

        // search - contains - returns a true or false
        if(myset.contains(32)){
            System.out.println("set contains 32");
        }

        if(!myset.contains(1)){
            System.out.println("set doesn't contain 1");
        }

        // deletion = remove
        myset.remove(12);
        System.out.println(myset);

        // print size
        int setSize = myset.size();
        System.out.println("size of set is "+ setSize);

        // print set
        System.out.println(myset);

        // since sets are unordered, cannot be iterated through indices
        // iterator
        Iterator<Integer> i = myset.iterator();
        while(i.hasNext()){
            int ele =i.next();
            System.out.println(ele);
        }

        // You can specify an initial value for the HashSet as a constructor argument
        HashSet<Integer> hs = new HashSet<>(10);
        // initialCapacity - 10


    }
}
