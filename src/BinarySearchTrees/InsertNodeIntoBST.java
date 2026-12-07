package BinarySearchTrees;

import BinaryTrees.LevelOrderTraversal;
import BinaryTrees.TreeNode;
import com.sun.source.tree.Tree;

public class InsertNodeIntoBST
{
    public static TreeNode insertIntoBST(TreeNode root, int val)
    {
        if(root == null)
            return new TreeNode(val);
        if(root.val < val)
            root.right = insertIntoBST(root.right, val);
        else
            root.left = insertIntoBST(root.left, val);
        return root;
    }

    public static TreeNode loopInsert(TreeNode root, int val)
    {
        if(root == null)
            return new TreeNode(val);

        TreeNode current = root;
        while(true)
        {
            if(current.val < val)
            {
                if(current.right==null) {
                    current.right = new TreeNode(val);
                    break;
                }
                else
                    current = current.right;

                if (current.left == null)
                {
                    current.left = new TreeNode(val);
                    break;
                }
                else
                    current = current.left;
            }
        }
        return root;
    }

    public static void main(String[] args)
    {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        //loopInsert(root, 9);
        insertIntoBST(root, 9);

        LevelOrderTraversal.printLevelOrder(root);

    }
}

