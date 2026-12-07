package DFS_OR_TreeDP;


import BinaryTrees.TreeNode;

public class MaximumPathSum
{
    public static  int getMaxPathSum(TreeNode root, int maxi)
    {
        if(root==null) return 0;

        int leftsum=Math.max(0,getMaxPathSum(root.left,maxi));
        int rightsum=Math.max(0,getMaxPathSum(root.right,maxi));
        maxi=Math.max(maxi,leftsum+rightsum+root.val);

        int sum = root.val + Math.max(leftsum,rightsum);
        return sum;
    }
}
