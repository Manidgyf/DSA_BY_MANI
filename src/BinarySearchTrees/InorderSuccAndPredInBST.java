package BinarySearchTrees;


import BinaryTrees.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class InorderSuccAndPredInBST {
    Integer successor;
    Integer predecessor;

    List<Integer> succPredBST(TreeNode root, int key) {
        //your code goes here
        if(successor(root,key)!=null) {
            return new ArrayList<>(List.of(successor, predecessor));
        }
        else {
            return new ArrayList<>();
        }
    }
    TreeNode successor(TreeNode root,int key)
    {
        if(root==null)
            return null;

        if(key>root.val)
        {
            predecessor= root.val;
            root=successor(root.right,key);
        }
        else if(key<root.val)
        {
            successor = root.val;
            root=successor(root.left,key);
        }
        else{
            successor(root.left,key);
            successor(root.right,key);
        }
        return root;
    }
}
