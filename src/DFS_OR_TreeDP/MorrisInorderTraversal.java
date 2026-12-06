package DFS_OR_TreeDP;

import BinaryTrees.TreeNode;
import com.sun.source.tree.Tree;

import java.util.ArrayList;

public class MorrisInorderTraversal
{
    public static void printMorrisInorderTraversal(TreeNode root)
    {
        ArrayList<Integer> res = new ArrayList<>();
        TreeNode cur,pred ;

        cur =root;

        while(cur!=null)
        {
            if(cur.left==null)
            {
               res.add(cur.val);
               cur = cur.right;
            }
            else
            {
                pred = cur.left;
                while(pred.right!=null&&pred.right!=cur)
                    pred=pred.right;
                if(pred.right==null)
                {
                    pred.right=cur;
                    cur = cur.left;
                }
                else
                {
                    pred.right=null;
                    res.add(cur.val);
                    cur = cur.right;
                }
            }
        }
        System.out.print(res);

    }
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);
        printMorrisInorderTraversal(root);
    }
}
