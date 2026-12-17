/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int[] findMode(TreeNode root) {
        HashMap<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();

        inorder(root, map);

        int max = 0;

        for (int freq : map.values()) {
            max = Math.max(max, freq);
        }

        for (int key : map.keySet()) {
            if (map.get(key) == max) {
                ans.add(key);
            }
        }
        return ans.stream().mapToInt(i -> i).toArray();
    }

    void inorder(TreeNode root, HashMap<Integer, Integer> map) {
        if (root == null) return;

        inorder(root.left, map);

        map.put(root.val, map.getOrDefault(root.val, 0) + 1);

        inorder(root.right, map);
    }
}

