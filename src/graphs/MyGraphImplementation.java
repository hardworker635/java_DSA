package graphs;
import java.nio.file.FileAlreadyExistsException;
import java.util.*;

public class MyGraphImplementation {
    // Arraylist is more optimized than linkedlist in terms of search and retrieval (O(1))

    // instance method to create a graph
    static ArrayList<Integer>[] createGraph(int N){
        // to remove null pointer exception, create an arraylist in each array item
        ArrayList<Integer>[] graph = new ArrayList[N];
        for(int i = 0; i < N; i++){
            graph[i] = new ArrayList<Integer>();
        }
        return graph;
    }
    // undirected graph
    static void addEdgesUndirected(ArrayList<Integer>[] graph,int source, int dest){
        graph[source].add(dest);
        graph[dest].add(source);
    }

    // directed
    static void addEdgesDirected(ArrayList<Integer>[] graph, int source, int dest){
        graph[source].add(dest);
    }
    static ArrayList<Integer> getNeighbors(ArrayList<Integer>[] graph, int vertex){
        return graph[vertex];
    }
    // bfs traversal
    static void bfsTraversal(ArrayList<Integer>[] graph, int source){
        // one of the implementation of queue interface is linkedlist - to remove the first element O(1)
        LinkedList<Integer> ll = new LinkedList<>();
        boolean[] visited = new boolean[graph.length];

        ll.add(source);
        while(ll.isEmpty() == false){ // keep running loop until queue is empty

            int store = ll.removeFirst();// removes the element and prints it out(equivalent to pop)
            if(visited[store] != true){
                System.out.print(store + " ");
                visited[store] = true;
                ll.addAll(getNeighbors(graph,store)); // you can also iterate through all the neighbors 
            }


        }

    }

    // dfs traversal - iterative approach using stack ds
    static void dfsTraversal(ArrayList<Integer>[] graph, int source){
        Stack<Integer> s1 = new Stack<>();
        int count = 0; // count the number of trues
        boolean[] vis = new boolean[graph.length];
        s1.push(source);

        while (count != 7){ // if count is 7 - exit (optimization - rather than waiting till stack is empty)
            int ele = s1.pop();
            if(vis[ele] == true){
                continue; // optimization
            }
            if(vis[ele] == false){
                System.out.print(ele + " ");
                for(int i = graph[ele].size() - 1; i >=0; i--){
                    s1.push(graph[ele].get(i));
                }
                count = count + 1;
                vis[ele] = true;
            }
        }
    }

    // recursive dfs
    static void recursiveDfs(ArrayList<Integer>[] graph, int curr, int count, boolean[] vis){
        // base condition
        if(count == 7){  // optionall - the recursive call doesn't need base case
            return;
        }
        if(vis[curr] == true){
            return;
        }
        if(vis[curr] == false){
            System.out.print(curr + " ");
            vis[curr] = true;
            count = count + 1;
            for(int i = 0; i < graph[curr].size(); i++){
                recursiveDfs(graph, graph[curr].get(i),count,vis);
            }
        }
        return;
    }
    // allPaths(graph, 0, 5, vis[], "0")
    static void allPaths(ArrayList<Integer>[] graph, int curr, int target, boolean vis[], String s1){
        //base condition
        if(curr == target){
            System.out.println(s1);
            return;
        }
        if(vis[curr] == true){
            return;
        }

        // task
        if(vis[curr] == false){

            for(int i = 0; i < graph[curr].size(); i++){
                // if(vis[graph[curr.get(i) != false) - condition can be placed here as well
                vis[curr] = true;
                allPaths(graph, graph[curr].get(i), target, vis, s1 + graph[curr].get(i));
                vis[curr] = false;
            }
            // the reason we make it true and then false, if that path has a way - true
            // no way - false
            // when you are trying a path - make it true
            // obstacle - false

        }
    }


    public static void main(String[] args) {
        int N = 4; // give nodes

//        ArrayList<Integer>[] g1 = createGraph(N);
//        addEdgesUndirected(g1,0,2);
//        addEdgesUndirected(g1,2,3);
//        addEdgesUndirected(g1,3,1);
//        addEdgesUndirected(g1,2,1);
//        System.out.println(getNeighbors(g1,2));

        ArrayList<Integer>[] g2 = createGraph(7);
        addEdgesUndirected(g2,0,1);
        addEdgesUndirected(g2,0,2);
        addEdgesUndirected(g2,1,3);
        addEdgesUndirected(g2,3,4);
        addEdgesUndirected(g2,3,5);
        addEdgesUndirected(g2,5,6);

        addEdgesUndirected(g2,2,4);
        addEdgesUndirected(g2,4,5);

        //bfsTraversal(g2,0); // start with a source
       // System.out.println();
        //dfsTraversal(g2,0);
        //System.out.println();
        boolean vis[] = new boolean[g2.length];
        // recursiveDfs(g2,0,0,vis);
        int source = 1;
        int target = 4;
        String s1 = "1";
        allPaths(g2,source,target,vis,s1);



    }
}
