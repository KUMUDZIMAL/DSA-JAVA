import java.util.*;
class Solution {
    ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {
      int V=adj.size();
      ArrayList<Integer> ans=new ArrayList<>();
      Stack<Integer> st=new Stack<>();
      boolean[] visited=new boolean[V];
      for(int i=0;i<V;i++){
          if(!visited[i]){
          DFS(0,visited,adj,ans,st);
          }
      }
    while(!st.isEmpty()){
        ans.add(st.pop());
    }
      
      return ans;
    }
    public void DFS(int node,boolean[] visited,ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> ans,Stack<Integer> st){
        visited[node]=true;
       
       for(int neighbour:adj.get(node)){
               if(!visited[neighbour]){
          DFS(neighbour,visited,adj,ans,st);
               }
      }
      st.push(node);
      
      
    }

   
}