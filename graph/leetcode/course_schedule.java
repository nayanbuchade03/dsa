package graph;

import java.util.*;

// Here we check for cycle in directed graph using DFS and BFS. If there is a cycle then we can't finish all courses.
// So we use dfs using inRec array in directed graph and bfs using indegree array to check for cycle in directed graph(Kahn's algorithm).

public class course_schedule{
    public static boolean dfsCycle( List<List<Integer>> adj, boolean[] visited, boolean[] inRec, int n, int u){
        visited[u]=true;
        inRec[u]=true;

        for(int v: adj.get(u)){
            if(!visited[v] && dfsCycle(adj, visited, inRec, n, v)) return true;
            else if(inRec[v]) return true;
        }

        inRec[u]=false;
        return false;
    }

    public static boolean bfsCycle(List<List<Integer>> adj, int[] indegree, int n){
        Queue<Integer> q=new LinkedList<>();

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

        return cnt==n;
    }

    public static boolean canFinishDFS(int n, int[][] prerequisites){
        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] arr: prerequisites){
            adj.get(arr[1]).add(arr[0]);
        }

        boolean[] visited=new boolean[n];
        boolean[] inRec=new boolean[n];

        for(int i=0;i<n;i++){
            if(!visited[i] && dfsCycle(adj, visited, inRec, n, i)){
                return false;
            }
        }
        return true;
    }

    public static boolean canFinishBFS(int n, int m, int[][] prerequisites){
        List<List<Integer>> adj=new ArrayList<>();
        int[] indegree=new int[n];
        
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] arr: prerequisites){
            adj.get(arr[1]).add(arr[0]);
            indegree[arr[0]]++;
        }
        
        return bfsCycle(adj, indegree, n);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        int numCourses = sc.nextInt();
        int m = sc.nextInt();
        int[][] prerequisites = new int[m][2];

        for (int i = 0; i < m; i++) {
            prerequisites[i][0] = sc.nextInt();
            prerequisites[i][1] = sc.nextInt();
        }

        // System.out.println("Can finish all courses: "+canFinishDFS(numCourses, prerequisites));
        System.out.println("Can finish all courses: "+canFinishBFS(numCourses, m, prerequisites));

        sc.close();
    }
}