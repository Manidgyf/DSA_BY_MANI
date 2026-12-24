package BinarySearchTrees;


import BinaryTrees.TreeNode;

class BSTfromPreorder {
    public TreeNode bstFromPreorder(int[] preorder) {
        return buildBST(0, preorder.length, preorder); // 1. Fixed typo: prorder -> preorder
    }

    public TreeNode buildBST(int li, int ri, int[] preorder) {
        if (li >= ri) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[li]);
        int cnt = ++li;

        // 2. Increment inside the loop body so cnt never overshoots or short-circuits inconsistently
        while (cnt < ri && root.val > preorder[cnt]) {
            cnt++;
        }

        // 3. Pass cnt directly (no - 1 needed!)
        root.left = buildBST(li, cnt, preorder);
        root.right = buildBST(cnt, ri, preorder);
        return root;
    }
}
