package graphs;
import java.util.*;

public class WeightedDirectedGraphImplementation {

    static ArrayList<WeightedDirectedEdge>[] createWeightedDirectedGraph(int N){
        ArrayList<WeightedDirectedEdge>[] g1 = new ArrayList[N];
        for(int i = 0; i < N; i++){
            g1[i] = new ArrayList<WeightedDirectedEdge>();
        }
        return g1;
    }
    // directed edges
    static void addDirectedEdges(ArrayList<WeightedDirectedEdge>[] graph, int source, int dest, int weight){
        graph[source].add(new WeightedDirectedEdge(source,dest,weight));
    }
    // algorithm to find shortest path from source to all vertices (using dfs algo)
    // initially current = zero (source)
    static int[] shortestWeightAllVertices(ArrayList<WeightedDirectedEdge>[] g1, int current, int store[], boolean[] vis){


        for(int i = 0; i < g1[current].size(); i++){
            int temp = g1[current].get(i).weight + store[current];
            if(vis[g1[current].get(i).dest] == true){
                if(temp < store[g1[current].get(i).dest]){
                    store[g1[current].get(i).dest] = temp;
                }
            }else{
                store[g1[current].get(i).dest] = temp;
            }
            vis[g1[current].get(i).dest] = true;
            shortestWeightAllVertices(g1,g1[current].get(i).dest, store,vis);
        }
         // needs to be changed
        return store;
    }



    public static void main(String[] args) {
//        int vertices = 4;
//        ArrayList<WeightedDirectedEdge>[] mygraph = createWeightedDirectedGraph(vertices);
//        addDirectedEdges(mygraph,0,1,10);
//        addDirectedEdges(mygraph,0,2,3);
//        addDirectedEdges(mygraph,0,3,2);
//        addDirectedEdges(mygraph,1,3,7);
//        addDirectedEdges(mygraph,2,3,6);
//        int store[] = new int[vertices]; // result array that stores all min distances from source to all vertices
//        int source = 0;
//        boolean[] visited = new boolean[vertices];
//        int result[] = shortestWeightAllVertices(mygraph,source,store,visited);
//        for(int i = 0; i < result.length; i++){
//            System.out.print(result[i] + " | ");
//        }
//        System.out.println();
//        int vertices2 = 6;
//        ArrayList<WeightedDirectedEdge>[] graph2 = createWeightedDirectedGraph(vertices2);
//        addDirectedEdges(graph2,0,1,2);
//        addDirectedEdges(graph2,1,3,7);
//        addDirectedEdges(graph2,3,5,1);
//        addDirectedEdges(graph2,0,2,4);
//        addDirectedEdges(graph2,2,4,3);
//        addDirectedEdges(graph2,4,5,5);
//        addDirectedEdges(graph2,1,2,1);
//        addDirectedEdges(graph2,4,3,2);
//        int store2[] = new int[vertices2];
//        boolean visited2[] = new boolean[vertices2];
//        int source2 = 0;
//        int result2[] = shortestWeightAllVertices(graph2,source2,store2,visited2);
//        for(int i = 0; i < result2.length; i++){
//            System.out.print(result2[i] + " | ");
//        }
//        System.out.println();
//        int vertices3 = 5;
//        ArrayList<WeightedDirectedEdge>[] graph3 = createWeightedDirectedGraph(vertices3);
//        addDirectedEdges(graph3,0,1,2);
//        addDirectedEdges(graph3,1,3,7);
//        addDirectedEdges(graph3,3,4,1);
//        addDirectedEdges(graph3,0,2,1);
//        addDirectedEdges(graph3,2,3,1);
//        int store3[] = new int[vertices3];
//        boolean visited3[] = new boolean[vertices3];
//        int source3 = 0;
//        int result3[] = shortestWeightAllVertices(graph3,source3,store3,visited3);
//        for(int i = 0; i < result3.length; i++){
//            System.out.print(result3[i] + " | ");
//        }

        // test my algorithm for negative edges
        int vertices4 = 5;
        ArrayList<WeightedDirectedEdge>[] graph4 = createWeightedDirectedGraph(vertices4);
        addDirectedEdges(graph4,0,1,5);
        addDirectedEdges(graph4,1,2,1);
        addDirectedEdges(graph4,1,3,2);
        addDirectedEdges(graph4,2,4,1);
        addDirectedEdges(graph4,4,3,-1);
        int store4[] = new int[vertices4];
        boolean visited4[] = new boolean[vertices4];
        int source4 = 0;
        int result4[] = shortestWeightAllVertices(graph4,source4,store4,visited4);
        for(int i = 0; i < result4.length; i++){
            System.out.print(result4[i] + " | ");
        }

    }
}
class WeightedDirectedEdge{
    int source;
    int dest;
    int weight;

    // constructor - for initialization
    WeightedDirectedEdge(int src, int dest, int wgt){
        this.source = src;
        this.dest = dest;
        this.weight = wgt;
    }
}
