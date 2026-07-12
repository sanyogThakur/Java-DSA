public class SP_138 {

    public static class Stack{

        public static class Node{
            int Data;
            Node Next;

            public Node(int Data){
                this.Data = Data;
                this.Next = null;
            }
        }

        public Node Head = null;
        public Node Tail = null;

        public Boolean isEmpty(){
            return Head == null;
        }

        //push operation
        public void push(int data){
            //creating New Node
            Node newNode = new Node(data);

            //corner case if it's first Node
            if(Head == null){
                Head = Tail = newNode;
                return;
            }

            newNode.Next = Head;
            Head = newNode;
            return;
        }

        public int pop(){
            if(Head == null){
                System.out.println("Stack is Empty");
                return -1;
            }
            int a = Head.Data;
            Head = Head.Next;
            return a;
        }

        public void peek(){
            if(Head == null){
                System.out.println("Stack is Empty");
                return;
            }
            System.out.println(Head.Data);
        }

    }

    public static void main(String[] args) {
        Stack obj1 = new Stack();

        obj1.push(1);
        obj1.push(2);
        obj1.push(3);

        int a = obj1.pop();
        System.out.println(a);
        obj1.peek();
    }
}
