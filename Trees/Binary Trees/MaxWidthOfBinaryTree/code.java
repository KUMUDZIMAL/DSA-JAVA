// ✅ Time Complexity Explanation

// Best Case — O(N)
// Even in the best case (skewed or balanced), the BFS must still visit every node once to compute widths → so O(N).

// Average Case — O(N)
// For a typical/random binary tree, level-order traversal still touches all nodes → so O(N).

// Worst Case — O(N)
// Even for the worst case (very wide tree or very deep tree), BFS still processes every node once → so O(N).

// 👉 Conclusion:
// TC is always O(N) because BFS must visit all nodes to compute widths.

// ✅ Space Complexity Explanation

// Best Case — O(1)
// If the tree is skewed, each level has only 1 node, so the BFS queue never holds more than 1 → O(1).

// Average Case — O(N)
// Most random trees have some level that contains a large number of nodes, often proportional to the total nodes → queue grows → O(N).

// Worst Case — O(N)
// In a perfectly balanced tree, the last level holds N/2 nodes, and BFS must store them in the queue → O(N).

// 👉 Conclusion:
// Space depends on maximum width of the tree, which ranges from 1 to N, so SC = O(width) → O(1) to O(N).


import java.util.*;

class TreeNode {
    int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
         this.left = left;
        this.right = right;
     }
  }
 
class Pair {
    TreeNode node;
    int num;
    Pair(TreeNode _node, int _num) {
        num = _num;
        node = _node;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int ans = 0;
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        while (!q.isEmpty()) {
            int size = q.size();
            int min = q.peek().num;
            int first = 0, last = 0;
            for (int i = 0; i < size; i++) {
                int cur_id = q.peek().num - min;
                TreeNode node = q.peek().node;
                q.poll();
                if (i == 0) first = cur_id;
                if (i == size - 1) last = cur_id;
                if (node.left != null)
                    q.offer(new Pair(node.left, cur_id * 2 + 1));
                if (node.right != null)
                    q.offer(new Pair(node.right, cur_id * 2 + 2));
            }
            ans = Math.max(ans, last - first + 1);
        }
        return ans;
    }
}