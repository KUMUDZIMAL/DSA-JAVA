class Solution {
    public int findPages(int[] arr, int k) {
   int n=arr.length;
    long left=0;
   long sum=0;
   long ans=0;
     if(k > n) return -1;
   for(int i=0;i<n;i++){
       sum=sum+arr[i];
   }
      long right=sum;
   while(left<=right){
     long mid=left+(right-left)/2;
       if(isValid(arr,n,k,mid)){
           ans=mid;
           right=mid-1;
       }
       else{
           left=mid+1;
       }
   }
   return (int) ans;
}
   public boolean isValid(int[] arr,int n,int k,long mid){
       int stu=1;
       int pages=0;
       for(int i=0;i<n;i++){
           if(arr[i]>mid) return false;
           if(pages+arr[i]<=mid){
               pages+=arr[i];
               
           }
           else{
               stu++;
               pages=arr[i];
           }
       }
       if(stu<=k) return true;
       else return false;
   } 
    
}