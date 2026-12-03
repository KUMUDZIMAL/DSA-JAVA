import java.util.*;
class Solution {
    static int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
     int V=adj.size();
     boolean[] isMSTset=new boolean[V];
     PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
     int sum=0;
     pq.add(new int[]{0,0});
    while (!pq.isEmpty()){
       int[] curr=pq.poll();
       int wt=curr[0];
       int node=curr[1];
       
       if(!isMSTset[node]){
           isMSTset[node]=true;
           sum=sum+wt;
           for(ArrayList<Integer> neighbour:adj.get(node)){
               int adjNode=neighbour.get(0);
               int edgeWeight=neighbour.get(1);
               if(!isMSTset[adjNode]){
                   pq.add(new int[]{edgeWeight,adjNode});
               }
           }
       }
     }
     return sum;
        
    }
}