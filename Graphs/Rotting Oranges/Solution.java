    import java.util.*;
    class cellTime{
        int row;
        int col;
        int time;
        cellTime(int row,int col,int time){
            this.row=row;
            this.col=col;
            this.time=time;
        }
    }
class Solution {

    public int orangesRotting(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean[][] visited=new boolean[n][m];
        int ans=0;
        Queue<cellTime> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==2){
                      q.add(new cellTime(i,j,0));
                      visited[i][j]=true;
                }
            }
        }
        while(!q.isEmpty()){
            cellTime curr=q.poll();
            int row=curr.row;
            int col=curr.col;
            int time=curr.time;
            ans=Math.max(ans,time);
            if(row-1>=0 && !visited[row-1][col] && grid[row-1][col]==1){
              q.add(new cellTime(row-1,col,time+1));
              visited[row-1][col]=true;
            }
            if(col-1>=0 && !visited[row][col-1] && grid[row][col-1]==1){
                q.add(new cellTime(row,col-1,time+1));
                 visited[row][col-1]=true;
            }
                 if(row+1<n && !visited[row+1][col] && grid[row+1][col]==1){
                q.add(new cellTime(row+1,col,time+1));
                 visited[row+1][col]=true;
            }
                 if(col+1<m && !visited[row][col+1] && grid[row][col+1]==1){
                q.add(new cellTime(row,col+1,time+1));
                 visited[row][col+1]=true;
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1 && !visited[i][j]){
                    return -1;
                }
            }
        }
        return ans;
    }
}