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
        Map<Integer, Integer> map = new HashMap<>();
        int maxFreq = find(root, map);
        
        List<Integer> modes = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == maxFreq) {
                modes.add(entry.getKey());
            }
        }
        
        int[] res = new int[modes.size()];
        for (int i = 0; i < modes.size(); i++) {
            res[i] = modes.get(i);
        }
        return res;
    }

    private int find(TreeNode root, Map<Integer, Integer> map) {
        if (root == null) return 0;
        
        int freq = map.getOrDefault(root.val, 0) + 1;
        map.put(root.val, freq);
        
        int leftMax = find(root.left, map);
        int rightMax = find(root.right, map);
        
        return Math.max(freq, Math.max(leftMax, rightMax));
    }
}
