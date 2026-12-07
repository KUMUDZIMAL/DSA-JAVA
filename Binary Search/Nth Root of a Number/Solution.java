class Solution {

    public int helper(int mid, int n, int m) {
        long ans = 1;

        for (int i = 1; i <= n; i++) {
            ans = ans * mid;

            if (ans > m) {
                return 2;
            }
 

        }
        if (ans == m) {
            return 1;
        }

 
        return 0;
    }

    public int nthRoot(int n, int m) {
          if (m == 0) return 0;
        int left = 1;
        int right = m;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            int midans = helper(mid, n, m);

            if (midans == 1) {
                return mid;
            }
            else if (midans == 0) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        return -1;
    }
}
