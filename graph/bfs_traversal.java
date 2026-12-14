package graph;

import java.util.*;

public class bfs_traversal{

    public static void bfsTraversal(List<List<Integer>> adj, boolean[] visited, List<Integer> ans, int u){
        Queue<Integer> que=new LinkedList<>();

        que.add(u);
        ans.add(u);
        visited[u]=true;

        while(!que.isEmpty()){
            int x=que.poll();

            for(int v: adj.get(x)){
                if(!visited[v]){
                    que.add(v);
                    ans.add(v);
                    visited[v]=true;
                }
            }
        }
    }

    public static List<Integer> bfs(List<List<Integer>> adj){
        boolean[] visited= new boolean[adj.size()];

        List<Integer> ans=new ArrayList<>();

        // connected graph, so we can call bfs for any vertex, here we are calling for 0th vertex
        bfsTraversal(adj, visited, ans, 0);

        // disconnected graph, so we need to call bfs for all vertices
        // for(int i=0;i<adj.size();i++){
        //     if(!visited[i]){
        //         bfsTraversal(adj, visited, ans, i);
        //     }
        // }

        return ans;
    }

    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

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

        List<Integer> ans=bfs(adj);

        for(int i: ans){
            System.out.print(i+" ");
        }
        sc.close();
    }
}