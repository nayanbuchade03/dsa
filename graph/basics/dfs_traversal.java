package graph;

import java.util.*;

public class dfs_traversal{

    public static void dfsTraversal(List<List<Integer>> adj, boolean[] visited, List<Integer> ans, int u){
        visited[u]=true;
        ans.add(u);

        for(int v: adj.get(u)){
            if(!visited[v]){
                dfsTraversal(adj, visited, ans, v);
            }
        }
    }

    public static List<Integer> dfs(List<List<Integer>> adj){

        boolean[] visited=new boolean[adj.size()];
        List<Integer> ans=new ArrayList<>();

        // Connected graph, so we can call dfs for any vertex, here we are calling for 0th vertex
        
        dfsTraversal(adj, visited, ans, 0);


        // Disconnected graph, so we need to call dfs for all vertices

        // for(int i=0;i<adj.size();i++){
        //     if(!visited[i]){
        //         dfsTraversal(adj, visited, ans, i);
        //     }
        // }

        return ans;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int V=sc.nextInt();
        int E=sc.nextInt();

        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }


        for(int i=0;i<E;i++){
            int u=sc.nextInt();
            int v=sc.nextInt();

            adj.get(u).add(v);
        }

        List<Integer> ans=dfs(adj);

        for(int i: ans){
            System.out.print(i+" ");
        }

        sc.close();
    }
}