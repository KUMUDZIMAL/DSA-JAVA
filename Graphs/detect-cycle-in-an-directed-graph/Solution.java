import java.util.*;
class Solution {
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj){
     int V=adj.size();
     boolean[] visited=new boolean[V];
     boolean[] recPath=new boolean[V];
     for(int i=0;i<V;i++){
        if(!visited[i]){
        if(DFS(i,adj,visited,recPath)){
           return true; 
        }
        }
     }
      
        return false;
     
    }
    
    public boolean DFS(int node,ArrayList<ArrayList<Integer>> adj,boolean[] visited,boolean[] recPath){
        visited[node]=true;
        recPath[node]=true;
        for(int neighbour:adj.get(node)){
         if(!visited[neighbour]){
            if(DFS(neighbour,adj,visited,recPath)){
                return true;
            }  
        }
        else if(recPath[neighbour]){
            return true;
        }
        }
         recPath[node]=false;
         return false;
      
    }
}