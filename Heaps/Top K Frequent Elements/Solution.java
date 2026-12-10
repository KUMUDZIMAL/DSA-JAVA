
import java.util.*;
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        int[] ans = new int[k];

        for(int i=0; i<n; i++) {
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(b[0],a[0])
        );

        for(int num : map.keySet()) {
            pq.offer(new int[]{map.get(num), num});
        }

        for(int i=0; i<k; i++) {
            ans[i] = pq.poll()[1];
        }

        return ans;
    }
}
