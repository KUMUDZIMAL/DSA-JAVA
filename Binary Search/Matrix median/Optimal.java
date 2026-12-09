
class Solution {
    public int median(int[][] mat) {
        int m = mat.length;
        int n = mat[0].length;

        int left = mat[0][0];
        int right = mat[0][n - 1];

        for (int i = 0; i < m; i++) {
        if(mat[i][0]<left){
            left=mat[i][0];
        }
        if(mat[i][n-1]>right){
           right=mat[i][n-1]; 
        }
        }

        int required = (m * n) / 2;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            int count = blackbox(mat, mid, m, n);

            if (count <= required) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return left;
    }

    public int blackbox(int[][] mat, int x, int m, int n) {
        int count = 0;

        for (int i = 0; i < m; i++) {
            int low = 0;
            int high = n - 1;

            while (low <= high) {
                int mid = low + (high - low) / 2;

                if (mat[i][mid] <= x) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            count += low;
        }

        return count;
    }
}
