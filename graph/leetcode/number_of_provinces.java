package graph;

import java.util.*;

// Here we use normal dfs and bfs to find the number of provinces in a graph. 
// A province is a group of directly or indirectly connected cities and no other cities 
// outside of the group. The graph is represented using an adjacency matrix or an adjacency list.
// We use count variable to count the number of provinces. We can use either dfs or bfs to 
// traverse the graph and mark the visited nodes.

public class number_of_provinces{
    static int n;

// dfs using adjacency matrix

    public static void dfs(int[][] arr, boolean[] visited, int u){
        visited[u]=true;

        for(int v=0;v<n;v++){
            if(!visited[v] && arr[u][v]==1){
                dfs(arr, visited, v);
            }
        }
    }

// dfs using adjacency list

    public static void dfs(List<List<Integer>> adj, boolean[] visited, int u){
        visited[u]=true;

        for(int v: adj.get(u)){
            if(!visited[v]){
                dfs(adj, visited, v);
            }
        }
    }

// bfs using adjacency matrix

    public static void bfs(int[][] arr, boolean[] visited, int u){
        Queue<Integer> q=new LinkedList<>();

        visited[u]=true;
        q.add(u);

        while(!q.isEmpty()){
            int curr=q.poll();

            for(int v=0;v<n;v++){
                if(!visited[v] && arr[curr][v]==1){
                    visited[v]=true;
                    q.add(v);
                }
            }
        }
    }

// bfs using adjacency list

    public static void bfs(List<List<Integer>> adj, boolean[] visited, int u){
        Queue<Integer> q=new LinkedList<>();

        visited[u]=true;
        q.add(u);

        while(!q.isEmpty()){
            int curr=q.poll();
            for(int v: adj.get(curr)){
                if(!visited[v]){
                    visited[v]=true;
                    q.add(v);
                }
            }
        }
    }

// dfs 

    public static int findProvincesDFS(int[][] arr){
        n=arr.length;

        // using adjacency matrix as graph representation

        /*
        boolean[] visited=new boolean[n];
        int cnt=0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(arr,visited,i);
                cnt++;
            }
        }
        */

        // using adjacency list as graph representation
    
        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int u=0;u<n;u++){
            for(int v=0;v<n;v++){
                if(arr[u][v]==1){
                    adj.get(u).add(v);
                    adj.get(v).add(u);
                }
            }
        }

        boolean[] visited=new boolean[n];
        int cnt=0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(adj,visited,i);
                cnt++;
            }
        }

        return cnt;
    }

// bfs
    public static int findProvincesBFS(int[][] arr){
        n=arr.length;

        // Using adjacency matrix as graph representation

        /*
        boolean[] visited=new boolean[n];
        int cnt=0;
        
        for(int u=0;u<n;u++){
            for(int v=0;v<n;v++){
                if(!visited[u] && arr[u][v]==1){
                    bfs(arr, visited, u);
                    cnt++;
                }
            }
        }
        */

        // Using adjacency List as graph representation

        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int u=0;u<n;u++){
            for(int v=0;v<n;v++){
                if(arr[u][v]==1){
                    adj.get(u).add(v);
                    adj.get(v).add(u);
                }
            }
        }

        boolean[] visited=new boolean[n];
        int cnt=0;

        for(int i=0;i<n;i++){
            if(!visited[i]){
                bfs(adj, visited, i);
                cnt++;
            }
        }

        return cnt;
    }

// main

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int m=sc.nextInt();
        int n=sc.nextInt();

        int[][] arr=new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        // int provinces=findProvincesDFS(arr);
        int provinces=findProvincesBFS(arr);

        System.out.println("Number of provinces are: "+provinces);
    }
}