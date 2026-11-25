import java.util.HashMap;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class SP_215 {

    public static class Node{

        int data;
        Node left;
        Node right;

        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }

    }

    public static class BinaryTree {
        static int idx = -1;

        public Node TreeBuilder(int[] elements){
            idx++;

            if(elements[idx] == -1){
                
                return null;
            }

            Node newNode = new Node(elements[idx]);

            newNode.left = TreeBuilder(elements);

            newNode.right = TreeBuilder(elements);

            return newNode;
        }

        public static  void PreOrder(Node root){
            if(root == null){
                return;
            }

            System.out.print(root.data+" ");

            PreOrder(root.left);

            PreOrder(root.right);
        }

        public void InOrder(Node root){
            if(root == null){
                return;
            }

            InOrder(root.left);

            System.out.print(root.data+" ");

            InOrder(root.right);
        }

        public void PostOrder(Node root){
            if(root == null){
                return;
            }

            PostOrder(root.left);

            PostOrder(root.right);

            System.out.print(root.data+" ");
        }

        public void LevelOrder(Node root){
            if(root == null){
                return;
            }

            Queue<Node> q1 = new LinkedList<>();

            //Put root Node In Queue
            q1.add(root);
            q1.add(null);

            while (!q1.isEmpty()) {
                //retrive current node
                Node currNode = q1.remove();

                //Checking Whether Current Node is Null or Not.
                if(currNode == null){
                    System.out.println();
                    if(q1.isEmpty()){
                        break;
                    }else{
                        q1.add(null);
                    }
                }else{
                    System.out.print(currNode.data+" ");
                    if(currNode.left != null){
                        q1.add(currNode.left);
                    }

                    if(currNode.right != null){
                        q1.add(currNode.right);
                    }
                }
            }
        }

        public static int Height(Node root){
            //base case 
            if(root == null){
                return 0;
            }

            //Calculate height of left subtree
            int LH = Height(root.left);

            //Calculate height of Right subtree
            int RH = Height(root.right);

            //Calculating Max Height Whether from Left Tree Or Right Tree
            int MaxHeight = Math.max(LH, RH) + 1;
            
            return MaxHeight;
        }

        public static int Count(Node root){
            //base case 
            if(root == null){
                return 0;
            }

            //Calculate count of left subtree
            int LH = Count(root.left);

            //Calculate count of Right subtree
            int RH = Count(root.right);

            //Calculating Count from Left Tree And Right Tree the +1 is only returning current recursion Node 
            int TotalCount = LH + RH + 1;
            
            return TotalCount;
        }

        public static int SumofTotalNodes(Node root){
            //base case 
            if(root == null){
                return 0;
            }

            int SumofLeft = SumofTotalNodes(root.left);
            int SumofRight = SumofTotalNodes(root.right);
            
            int CurrentSum = root.data;

            return SumofLeft + SumofRight + CurrentSum;
        }

        public static int Diameter(Node root){

            if(root == null){
                return 0;
            }

            int LD = Diameter(root.left);
            int RD = Diameter(root.right);
            int LH = Height(root.left);
            int RH = Height(root.right);

            int self = (LH+RH+1);
            return Math.max(Math.max(LD, RD), self); 

        }

        public static class Info{
            int dm;
            int ht;

            Info(int dm, int ht){
                this.dm = dm;
                this.ht = ht;
            }
        }

        public static Info Diameter2(Node root){
            if(root == null){
                return new Info(0, 0);
            }

            Info LeftInfo = Diameter2(root.left);
            Info RightInfo = Diameter2(root.right);
            int FinalDm = Math.max(Math.max(LeftInfo.dm, RightInfo.dm), (LeftInfo.ht + RightInfo.ht)+1);

            return new Info(FinalDm, Math.max(LeftInfo.ht, RightInfo.ht)+1);
        }

        public static Boolean SubTree(Node root, Node subroot){
            if(root == null){
                return false;
            }

            if(root.data == subroot.data){
                return helper(root, subroot);
            }

            return SubTree(root.left, subroot) || SubTree(root.right, subroot);
        }

        public static Boolean helper(Node root, Node subroot) {
            // Both are null → trees match
            if (root == null && subroot == null) {
                return true;
            }

            // One is null and the other isn't → trees don't match
            if (root == null || subroot == null) {
                return false;
            }

            // Data doesn't match
            if (root.data != subroot.data) {
                return false;
            }

            // Check left and right subtrees
            return helper(root.left, subroot.left) && helper(root.right, subroot.right);
        }

        public static class Info2{
            Node node;
            int hd;

            Info2(Node node, int hd){
                this.node = node;
                this.hd = hd;
            }

        }

        public static void topView(Node root){
            HashMap<Integer,Node> map = new HashMap<>();
            Queue<Info2> q2 = new LinkedList<>();
            int min = 0, max = 0;

            q2.add(new Info2(root, 0));
            q2.add(null);
            
            while(!q2.isEmpty()){

                Info2 curr = q2.remove();
                if(curr == null){
                    if(q2.isEmpty()){
                        break;
                    }else{
                        q2.add(null);
                    }
                }else{
                    //Puting in Hashmap
                    if(!map.containsKey(curr.hd)){
                        map.put(curr.hd, curr.node);
                    }

                    if(curr.node.left != null){
                        q2.add(new Info2(curr.node.left, curr.hd-1));
                        min = Math.min(min, curr.hd-1);
                    }

                    if(curr.node.right != null){
                        q2.add(new Info2(curr.node.right, curr.hd+1));
                        max = Math.max(max, curr.hd+1);
                    }

                }

            }

            for(int i=min;i<=max;i++){
                System.out.print(map.get(i).data+" ");
            }
        }

        public static void kthLevel(Node root, int lev, int kthLev){
            if(root == null){
                return;
            }

            if(lev == kthLev){
                System.out.print(root.data+" ");
                return;
            }

            kthLevel(root.left, lev+1, kthLev);
            kthLevel(root.right, lev+1, kthLev);
        }
        
        public static int path(Node root, int n1, int n2){

            ArrayList<Integer> path1 = new ArrayList<>();
            ArrayList<Integer> path2 = new ArrayList<>();

            int Ans = -1;

            Boolean gotNum1 = getPath(root,n1,path1);
            Boolean gotNum2 = getPath(root,n2,path2);

            if((gotNum1 && gotNum2) != true){
                return Ans;
            }

            int i=0;
            while(i < path1.size() && i < path2.size()){
                if(!path1.get(i).equals(path2.get(i))){
                    break;
                }
                i++;
            }

            Ans = path1.get(i-1);

            return Ans;

        }

        public static Boolean getPath(Node root, int n, ArrayList<Integer> list){
            //base case
            if(root == null){
                return false;
            }
            
            list.add(root.data);
            
            if(root.data == n){
                return true;
            }
            else if(getPath(root.left, n, list)){
                return true;
            }
            else if(getPath(root.right, n, list)){
                return true; 
            }

            list.remove(list.size()-1);
            return false;
        }

        public static Node lca(Node root, int n1, int n2){
            if(root == null || root.data == n1 || root.data == n2){
                return root;
            }

            Node leftTree = lca(root.left, n1, n2);
            Node rightTree = lca(root.right,n1,n2);

            if(leftTree == null){
                return rightTree;
            }

            if(rightTree == null){
                return leftTree;
            }

            return root;
        }

        public static int dis(Node root, int n1, int n2){
            Node LCA = lca(root, n1, n2);

            int disofN1 = helper2(LCA, n1);
            int disofN2 = helper2(LCA, n2);

            return  disofN1 + disofN2;
        }

        public static int helper2(Node root, int n){
            if(root == null){
                return -1;
            }

            if(root.data == n){
                return 0;
            }

            int leftCall = helper2(root.left, n);
            int rightCall = helper2(root.right, n);

            if(leftCall == -1 && rightCall == -1){
                return -1;
            }

            if(leftCall != -1){
                return leftCall+1;
            }
            
            return rightCall+1;
            
        }

        public static int kthAncestor(Node root, int n,int k){
            //Base case 
            if(root == null){
                return -1;
            }

            if(root.data == n){
                return 0;
            }

            int leftCall = kthAncestor(root.left, n, k);
            int rightCall = kthAncestor(root.right, n, k);

            if(leftCall == -1 && rightCall == -1){
                return -1;
            }

            int Max = Math.max(leftCall, rightCall);

            if(Max+1 == k){
                return root.data;
            }

            return Max+1;
        }

        public static int sumTree(Node root){
            if(root == null){
                return 0;
            }

            int DATA = root.data;

            int leftCall = sumTree(root.left);
            int rightCall = sumTree(root.right);

            int Total = leftCall + rightCall;

            root.data = Total;

            return DATA + Total;
        }

    }

    public static void main(String[] args) {
        /* 
        int[] elements = {1,2,4,-1,-1,5,-1,-1,3,-1,6,-1,-1};

        BinaryTree t1 = new BinaryTree();

        Node root=t1.TreeBuilder(elements);

        t1.LevelOrder(root);
        */

        /*
                1
              /   \
             2     3
            / \     \
           4   5     6
        
        */

        //Calculating Height Code

            /* 
            Node root = new Node(1);
            root.left = new Node(2);
            root.right = new Node(3);
            root.left.left = new Node(4);
            root.left.right = new Node(5);
            root.right.right = new Node(6);

            System.out.println(BinaryTree.Height(root));
            */

        //Calculating Count How Many Node Are There in a tree & sumofTotal Nodes data value & Diameter of Tree
        /* 
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);
        root.right.left = new Node(7);

        System.out.println(BinaryTree.Diameter2(root).dm);
        */

        //Code for Subtree Check and for Top View Question
            //Main Tree 
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

            //Subroot Tree;
        Node Subroot = new Node(2);
        Subroot.left = new Node(4);
        Subroot.right = new Node(5);

        //System.out.println(BinaryTree.SubTree(root, Subroot));
        
        BinaryTree.sumTree(root);

        BinaryTree.PreOrder(root);
    }
}