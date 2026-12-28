package graph;

import java.util.*;

public class bfs_cycle_directed_kahns_algo{
    public static boolean bfsCycle(List<List<Integer>> adj){
        int n=adj.size();
        int[] indegree=new int[n];
        Queue<Integer> q=new LinkedList<>();

        for(int u=0;u<n;u++){
            for(int v: adj.get(u)){
                indegree[v]++;
            }
        }

        int cnt=0;

        for(int i=0;i<n;i++){
            if(indegree[i]==0){
                q.add(i);
                cnt++;
            }
        }

        while(!q.isEmpty()){
            int u=q.poll();
            for(int v: adj.get(u)){
                indegree[v]--;
                if(indegree[v]==0){
                    q.add(v);
                    cnt++;
                }
            }
        }
        return cnt != n;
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

        System.out.println("The graph contains cycle: "+bfsCycle(adj));
    }
}