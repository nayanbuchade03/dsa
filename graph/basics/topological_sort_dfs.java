package graph;

import java.util.*;

public class topological_sort_dfs{

    public static void topoDfs(List<List<Integer>> adj, boolean[] visited, Stack<Integer> st, int u){
        visited[u]=true;

        for(int v: adj.get(u)){
            if(!visited[v]) topoDfs(adj, visited, st, v);
        }

        st.push(u);
    }

    public static ArrayList<Integer> topo_sort(List<List<Integer>> adj){
        boolean[] visited= new boolean[adj.size()];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<adj.size();i++){
            if(!visited[i]) topoDfs(adj, visited, st, i);
        }

        ArrayList<Integer> ans=new ArrayList<>();

        while(!st.isEmpty()){
            ans.add(st.pop());
        }
        return ans;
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
        
        ArrayList<Integer> sol=topo_sort(adj);

        for(int i: sol){
            System.out.print(i+" ");
        }
        
        sc.close();
        
    }
}