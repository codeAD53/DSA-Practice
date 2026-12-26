package Trees.LCM_2Tree;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val){
        this.val = val;
    }
}

public class Solution {

    private int gcd(int a, int b){
        while (b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private int lcm(int a, int b){
        if(a == 0 || b == 0){
            return 0;
        }
        return (a / gcd(a, b)) * b;
    }

    public TreeNode lcmTree(
        TreeNode root1,
        TreeNode root2
    ){
        if(root1 == null || root2 == null){
            return null;
        }

        TreeNode result = new TreeNode(
            lcm(root1.val, root2.val)
        );

        result.left = lcmTree(root1.left, root2.left);
        result.right = lcmTree(root1.right, root2.right);

        return result;
    }
    public static void main(String[] args) {
        TreeNode root1 = new TreeNode(4);
        root1.left = new TreeNode(6);
        root1.right = new TreeNode(8);

        TreeNode root2 = new TreeNode(6);
        root2.left = new TreeNode(9);
        root2.right = new TreeNode(12);

        Solution solution = new Solution();
        TreeNode result = solution.lcmTree(root1, root2);

        System.out.print("LCM tree (preorder): ");
        printPreorder(result);
        System.out.println();
    }

    private static void printPreorder(TreeNode root) {
        if (root == null) {
            return;
        }

        System.out.print(root.val + " ");
        printPreorder(root.left);
        printPreorder(root.right);
    }
}
