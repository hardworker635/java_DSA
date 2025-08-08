package graphs;
import java.util.*;
public class WeightGraphVideo {

    static ArrayList<WeightedEdge>[] createGraph(int N){
        ArrayList<WeightedEdge>[] graph = new ArrayList[N];
        for(int i = 0; i < N; i++){ // remove the NullPointerException
            graph[i] = new ArrayList<WeightedEdge>();
        }
        return graph;
    }
    // undirected
    static void addWeightedEdges(ArrayList<WeightedEdge>[] g1, int source, int dest, int weight){
        g1[source].add(new WeightedEdge(source,dest,weight));
        g1[dest].add(new WeightedEdge(dest,source,weight));
    }
    // directed
    // we can consider this scenario as well

    static HashMap<Integer,Integer> getNeighbors(ArrayList<WeightedEdge>[] g1, int Vertex){
        HashMap<Integer,Integer> friends = new HashMap<>();
        int siz = g1[Vertex].size();
        for (int i = 0; i < siz; i++){
            friends.put(g1[Vertex].get(i).dest,g1[Vertex].get(i).weight);
        }
        return friends;
    }
    static int minWeight = Integer.MAX_VALUE; // store the MAX value possible
    static String shortestPath = "";

    static void shortestPathAlgo(ArrayList<WeightedEdge>[] graph, int source, int target, boolean[] vis, String s1, int weight){
        // base case
        if(source == target){
            if(weight < minWeight){
                minWeight = weight;
                shortestPath = s1;
            }
        }


        // task
        if(vis[source] == true){
            return;
        }
        for(int i = 0; i < graph[source].size(); i++){
            vis[source] = true;
            shortestPathAlgo(graph, graph[source].get(i).dest, target, vis, s1 + graph[source].get(i).dest, weight + graph[source].get(i).weight);
            vis[source] = false;
        }
    }



    public static void main(String[] args) {
        ArrayList<WeightedEdge>[] graph = createGraph(4);
        addWeightedEdges(graph,0,2,2);
        addWeightedEdges(graph,2,3,-1);
        addWeightedEdges(graph,2,1,10);
        addWeightedEdges(graph,3,1,5);
        //System.out.println(getNeighbors(graph,2));

        // finding shortest path from source to destination
        ArrayList<WeightedEdge>[] g2 = createGraph(4);
        addWeightedEdges(g2,0,1,1);
        addWeightedEdges(g2,0,2,2);
        addWeightedEdges(g2,1,2,2);
        addWeightedEdges(g2,1,3,10);
        addWeightedEdges(g2,2,3,3);

        boolean visited[] = new boolean[4];
        shortestPathAlgo(g2,0,3,visited,"0",0);
        System.out.println(minWeight);
        System.out.println(shortestPath);








    }



}
class WeightedEdge{ // mimic a real world entity - object oriented programming
    int source;
    int dest;
    int weight;

    // constructor
    WeightedEdge(int a, int b, int c){
        this.source =  a;
        this.dest = b;
        this.weight = c;
    }
}
