package graph;

import java.util.*;

public class topological_sort_bfs_kahns_algo{
    public static ArrayList<Integer> kahns_algo(List<List<Integer>> adj){
        int n=adj.size();

        Queue<Integer> q=new LinkedList<>();
        int[] indegree=new int[n];
        ArrayList<Integer> ans=new ArrayList<>();

        for(int u=0;u<n;u++){
            for(int v: adj.get(u)){
                indegree[v]++;
            }
        }

        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int u=q.poll();
            ans.add(u);

            for(int v: adj.get(u)){
                indegree[v]--;
                if(indegree[v]==0){
                    q.add(v);
                }
            }
        }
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

        ArrayList<Integer> ans= kahns_algo(adj);

        for(int i: ans){
            System.out.print(i+" ");
        }
    }
}