package DFS_OR_TreeDP;

import BinaryTrees.TreeNode;

import java.util.ArrayList;

public class FlattenBinaryTreeToLinkedList
{
    public static void printFlatennedBT(TreeNode root)
    {
        TreeNode cur,pred ;
        cur =root;

        while(cur!=null)
        {
            if(cur.left!=null)
            {
                pred = cur.left;
                while(pred.right!=null)
                    pred=pred.right;

                pred.right=cur.right;
                cur.right=cur.left;
                cur.left=null;
            }
            cur = cur.right;
        }
    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        printFlatennedBT(root);

        while(root!=null)
        {
            System.out.print(root.val+" ");
            root = root.right;
        }
    }
}
