/*
Problem: Binary Tree Paths
LeetCode: 257
Difficulty: Easy

Approach: DFS + Recursion

Important Points:
1. Traverse tree using DFS.
2. Pass current path as String in recursion.
3. Use String.valueOf() to convert node value.
4. Use "->" as path separator.
5. Leaf node condition:
   root.left == null && root.right == null
6. Add path to result only at leaf node.
7. Handle null root separately.

Time Complexity: O(N * H) upper bound
Auxiliary Space: O(H)

Key Learning:
Each recursive call receives its own String path.
*/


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
    List<String> list;
    public List<String> binaryTreePaths(TreeNode root) {
        if(root == null)
        {
            return new ArrayList<>();
        }
        list = new ArrayList<>();
        String s = "";
        if(root.left==null && root.right==null)
        {
            s = s + String.valueOf(root.val);
            list.add(s);
            return list;
        }
        s = s + String.valueOf(root.val);
        path(s , root.left);
        path(s , root.right);
        return list;
    }
    void path(String s , TreeNode root)
    {
        if(root == null)
        return;
        s = s + "->" + String.valueOf(root.val);
        if(root.left==null && root.right==null)
        {
            list.add(s);
            return;
        }
        path(s , root.left);
        path(s , root.right);
    }
}
