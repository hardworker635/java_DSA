package graphs;

import java.util.*;
public class GraphImplementation {

    static void createGraph(ArrayList<Edge> graph[]){
        for(int i = 0; i < graph.length; i++ ){
            ArrayList<Edge> al = new ArrayList<>();
            graph[i] = al; // replace the null value
        }

        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1,2));
        graph[1].add(new Edge(1,3));
        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,2));



    }
    /// time complexity = O(number of neighbors)
    static ArrayList<Integer> getNeighbors(ArrayList<Edge>[] g1, int vertex){
        // returns an array of neighbors
        int siz = g1[vertex].size();
        ArrayList<Integer> store = new ArrayList<>();
        for(int i = 0; i < siz; i++){
            store.add(g1[vertex].get(i).dest);
        }
        return store;

    }



    public static void main(String[] args) {

        int N = 4;
        ArrayList<Edge>[] g1 = new ArrayList[N];
        // creating an array of type arraylist<graphs.Edge>
        createGraph(g1);
        System.out.println(getNeighbors(g1,3));


    }

}
class Edge{
    int source;
    int dest;

    Edge(int a, int b){ // constructor - gets called whenever a new object is created
        this.source = a;
        this.dest = b;

    }
} // edge is a custom created class - to model a real-world object