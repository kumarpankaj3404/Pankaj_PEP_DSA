public class BST {
    static class TreeNode{
        int val;
        TreeNode left = null;
        TreeNode right = null;
        public TreeNode(int x) {
            this.val = x;
        }
        public TreeNode(int x, TreeNode l, TreeNode r){
            this.val = x;
            this.left = l;
            this.right = r;
        }
    }
    public static void main(String[] args) {
        int arr[] = {-10,-3,0,3,10};
        TreeNode ans = getBST(arr, 0, arr.length - 1);
        Print(ans);
    }
    private static TreeNode getBST(int[] arr,int l,int r){
        if(l > r){
            return null;
        }
        int mid = (l + r )/2 ;
        return new TreeNode(arr[mid],getBST(arr, l, mid -1),getBST(arr, mid + 1, r));
    }
    private static void Print(TreeNode node){
        if(node == null) return;
        Print(node.left);
        System.out.println(node.val);
        Print(node.right);
        return;
    }
}
