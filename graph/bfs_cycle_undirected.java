package graph;

import java.util.*;

public class bfs_cycle_undirected{
    public static boolean checkCycle(List<List<Integer>> adj, boolean[] visited, int u){
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[] {u,-1});

        visited[u]=true;

        while(!q.isEmpty()){
            int x=q.peek()[0];
            int parent=q.peek()[1];

            q.poll();

            for(int v: adj.get(x)){
                if(!visited[v]){
                    visited[v]=true;
                    q.add(new int[] {v,x});
                }
                else if(v!=parent){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean bfsCycle(List<List<Integer>> adj){
        boolean[] visited=new boolean[adj.size()];

        // Connected graph, so we can call dfs for any vertex, here we are calling for 0th vertex

        // return checkCycle(adj, visited, 0);

        // Disconnected graph, so we need to call dfs for all vertices

        for(int i=0;i<adj.size();i++){
            if(!visited[i] && checkCycle(adj, visited, i)) return true;
        }
        return false;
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

        System.out.println("The graph contains cycle: "+ bfsCycle(adj));

        sc.close();
    }
}