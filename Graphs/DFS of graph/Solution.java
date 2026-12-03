import java.util.*;

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        int V=adj.size();
        ArrayList<Integer> ans=new ArrayList<>();
        boolean[] visited=new boolean[V];
       
           
            DFS(0,adj,visited,ans);
            
        
        return ans;
    }
    public void DFS(int node,ArrayList<ArrayList<Integer>> adj, boolean[] visited,ArrayList<Integer> ans){

        
        visited[node]=true;
        ans.add(node);
        for(int neighbour:adj.get(node)){
            if(!visited[neighbour]){
             
                DFS(neighbour,adj,visited,ans);
            }     
        }

    }
   
}