package Trees;

public class PracticeBinaryTree {


    public static void main(String[] args) {

        int preorderArr[] = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};


    }

}
class BinaryTree{



    // returns root tree node - given an array
    TreeNode createBinaryTree(int preorderArr[]){
        TreeNode root = new TreeNode(preorderArr[0]);
        for(int i = 1; i < preorderArr.length; i++){

        }
        return root;
    }

}
class TreeNode{
    int data; // assuming data in tree is an integer
    TreeNode leftChild;
    TreeNode rightChild;

    TreeNode(int data){
        this.data = data;
        this.leftChild = null;
        this.rightChild = null;
    }

}
