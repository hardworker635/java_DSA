package graphs;

import java.util.ArrayList;
import java.util.HashMap;

public class MyWeightedGraphImplementation {
    // array of arraylist of hashedmap
    static ArrayList<HashMap<Integer,Integer>>[] createGraph(int N){
        // to remove null pointer exception, create an arraylist in each array item
        ArrayList<HashMap<Integer,Integer>>[] graph = new ArrayList[N];
        for(int i = 0; i < N; i++){
            graph[i] = new ArrayList<HashMap<Integer,Integer>>();
        }
        return graph;
    }
    static void addWeightedEdges(ArrayList<HashMap<Integer,Integer>>[] g1, int source, int dest, int weight){
        HashMap<Integer,Integer> hp = new HashMap<>(); // create a new hashmap
        hp.put(dest,weight); // add one value
        g1[source].add(hp);
        HashMap<Integer,Integer> hp1 = new HashMap<>();
        hp1.put(source,weight);
        g1[dest].add(hp1);
    }
    static ArrayList<HashMap<Integer,Integer>> getNeighbors(ArrayList<HashMap<Integer,Integer>>[] g1, int Vertex){
        return g1[Vertex];
    }

    public static void main(String[] args) {
        int N = 4;
        ArrayList<HashMap<Integer,Integer>>[] g1 = createGraph(N);
        addWeightedEdges(g1,0,2,2);
        addWeightedEdges(g1,2,3,-1);
        addWeightedEdges(g1,3,1,5);
        addWeightedEdges(g1,2,1,10);
        System.out.println(getNeighbors(g1,2));
    }
}
