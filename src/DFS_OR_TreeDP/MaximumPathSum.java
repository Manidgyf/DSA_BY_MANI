package DFS_OR_TreeDP;


import BinaryTrees.TreeNode;

public class MaximumPathSum
{
    public static  int getMaxPathSum(TreeNode root, int maxi)
    {
        if(root==null) return 0;

        int leftsum=getMaxPathSum(root.left,maxi);
        int rightsum=getMaxPathSum(root.right,maxi);
        maxi=Math.max(maxi,leftsum+rightsum+root.val);

        int sum = root.val+root.val + Math.max(leftsum,rightsum);
        if(sum<0)
        {
            return 0;
        }
        else
            return sum;
    }
}
