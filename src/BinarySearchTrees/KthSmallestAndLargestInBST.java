package BinarySearchTrees;

import BinaryTrees.TreeNode;

import java.util.ArrayList;

public class KthSmallestAndLargestInBST {

    static int cnt = 0;
    static int k_small;
    static TreeNode KthSmallest(TreeNode root, int k)
    {
        if(root==null)
            return null;
        KthSmallest(root.left,k);
        if(++cnt==k)
            k_small = root.val;
        KthSmallest(root.right,k);
        return root;
    }

    public static void main(String[] args)
    {
        TreeNode root = new TreeNode(87);
        root.left = new TreeNode(62);
        root.right = new TreeNode(94);
        root.left.left = new TreeNode(48);
        root.left.right = new TreeNode(79);
        root.right.left = new TreeNode(89);
        root.right.right = new TreeNode(96);

        KthSmallest(root,2);
        System.out.println(k_small);
    }
}
