package BinarySearchTrees;


import BinaryTrees.TreeNode;

public class DeleteNodeFromBST {

        public TreeNode deleteNode(TreeNode root, int key) {
            if(root==null)
            {
                return null;
            }
            if(root.val==key)
            {
                return helper(root);
            }
            TreeNode node = root;
            while(root!=null)
            {
                if(root.val>key)
                {
                    if(root.left!=null && root.left.val==key)
                    {
                        root.left = helper(root.left);
                        break;
                    }
                    root=root.left;
                }
                else
                {
                    if(root.right!=null && root.right.val==key)
                    {
                        root.right = helper(root.right);
                        break;
                    }
                    root=root.right;
                }
            }
            return node;
        }
        public TreeNode helper(TreeNode root)
        {
            if(root.left==null)
            {
                return root.right;
            }
            if(root.right==null)
            {
                return root.left;
            }

            //we are promoting the right child to the deleted node spot
            TreeNode rt = root.right;
            //we promote the left child to the left most part of the right child
            TreeNode lt = root.left;

            TreeNode leftmostRight = rt;
            while(leftmostRight.left!=null)
                leftmostRight = leftmostRight.left;
            leftmostRight.left = lt;

            return rt;
        }
    }

