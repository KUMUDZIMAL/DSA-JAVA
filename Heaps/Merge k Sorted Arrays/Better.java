import java.util.*;
class Solution {
    public ArrayList<Integer> mergeArrays(int[][] mat) {
       int m=mat.length;
       int n=mat[0].length;
       PriorityQueue<Integer> pq=new PriorityQueue<>();
       for(int i=0;i<m;i++){
           
           for(int j=0;j<n;j++){
               pq.offer(mat[i][j]);
           }
       }
        ArrayList<Integer> ans=new ArrayList<>();
        for(int i=0;i<m*n;i++){
            ans.add(pq.poll());
        }
        return ans;
    }
    
} 