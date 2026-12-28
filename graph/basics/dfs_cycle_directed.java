package graph;

import java.util.*;

public class dfs_cycle_directed{
    public static boolean checkCycle(List<List<Integer>> adj, boolean[] visited, boolean[] inRec, int u){
        visited[u]=true;
        inRec[u]=true;

        for(int v: adj.get(u)){
            if(!visited[v] && checkCycle(adj, visited, inRec, v)) return true;
            else if(inRec[v]) return true;
        }
        inRec[u]=false;
        return false;
    }

    public static boolean dfsCycle(List<List<Integer>> adj){
        boolean[] visited=new boolean[adj.size()];
        boolean[] inRec=new boolean[adj.size()];        //seperate recursion stack to check if the node is already in the recursion stack or not

        for(int i=0;i<adj.size();i++){
            if(!visited[i] && checkCycle(adj, visited, inRec, i)) return true;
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

        System.out.println("The directed graph has cycle: "+ dfsCycle(adj));

        sc.close();
    }
}