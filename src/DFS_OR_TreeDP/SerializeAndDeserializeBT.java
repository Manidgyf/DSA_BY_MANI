package DFS_OR_TreeDP;

import BinaryTrees.*;
import com.sun.source.tree.Tree;

import java.util.*;
import java.util.logging.Level;

public class SerializeAndDeserializeBT
{
    static String serializeStr="";
    // Encodes a tree to a single string.
    public static void serialize(TreeNode root)
    {

        if(root==null) {
            serializeStr += "N,";
            return;
        }
        serializeStr+=Integer.toString(root.val)+",";
        serialize(root.left);
        serialize(root.right);
    }

    // Decodes your encoded data to tree.
    public static TreeNode deserialize(String data)
    {
        Queue<String> queue = new LinkedList<>(Arrays.asList(data.split(",")));

        return buildTree(queue);

    }
    private static TreeNode buildTree(Queue<String> queue) {
        String val = queue.poll(); // Always poll once at the start

        if (val == null || val.equals("N")) {
            return null;           // Base case: handles empty tree, left nulls, and right nulls
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = buildTree(queue);
        node.right = buildTree(queue);
        return node;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        serialize(root);
        System.out.println(serializeStr);
        TreeNode node = deserialize(serializeStr);
        LevelOrderTraversal.printLevelOrder(node);
    }
}
