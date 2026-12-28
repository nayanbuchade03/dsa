package graph;

import java.util.*;

public class dfs_cycle_undirected{

    public static boolean checkCycle(List<List<Integer>> adj, boolean[] visited, int u, int parent){
        visited[u]=true;

        for(int v: adj.get(u)){
            if(parent==v) continue;
            if(visited[v]) return true;
            if(checkCycle(adj, visited, v, u)) return true;
        }
        return false;
    }

    public static boolean dfsCycle(List<List<Integer>> adj){
        boolean[] visited=new boolean[adj.size()];

        // Connected graph, so we can call dfs for any vertex, here we are calling for 0th vertex

        return checkCycle(adj, visited, 0, -1);

        // Disconnected graph, so we need to call dfs for all vertices

        // for(int i=0;i<adj.size();i++){
        //     if(!visited[i] && checkCycle(adj, visited, i, -1)) return true;
        // }
        // return false;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int U=sc.nextInt();
        int E=sc.nextInt();

        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<U;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<E;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();

            adj.get(u).add(v);
        }

        System.out.println("Cycle is present in graph: "+ dfsCycle(adj));

        sc.close();
    }
}