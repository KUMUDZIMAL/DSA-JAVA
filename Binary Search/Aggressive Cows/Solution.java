import java.util.*;
class Solution {
    public int aggressiveCows(int[] arr, int k) {
      int n=arr.length;
       Arrays.sort(arr);
     int left=1;
     int right=arr[n-1] - arr[0];
     int ans=-1;
    
     while(left<=right){
         int mid=left+(right-left)/2;
         if(isPossible(arr,k,mid,n)){
             ans=mid;
             left=mid+1;
         }
         else{
             right=mid-1;
         }
     }
     return ans;
        
    }
    public boolean isPossible(int[] arr,int k,int mid,int n){
        int cows=1;
        int lastplacedcowpos=arr[0];
        for(int i=1;i<n;i++){
            if(arr[i]-lastplacedcowpos>=mid){
                cows++;
                lastplacedcowpos=arr[i];
            }
            if(cows==k){
                return true;
            }
        }
        return false;
    }
}
