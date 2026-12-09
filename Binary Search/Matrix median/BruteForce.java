import java.util.*;
class BruteForce {
    public int median(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;
        int[] arr=new int[n*m];
        int k=0;
           for(int i=0;i<m;i++){
               for(int j=0;j<n;j++){
                arr[k++]=mat[i][j];
               }
           }
           Arrays.sort(arr);
           int median=arr[(n*m)/2];
           return median;
}
    
}
