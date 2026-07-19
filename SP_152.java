public class SP_152 {

    public static class Queue{

        public Node head = null;
        public Node tail = null;

        public static class Node{

            public int data;
            public Node next;

            Node(int data){
                this.data = data;
                this.next = null;
            }
        }

        public boolean isEmpty(){
            if(head == null){
                return true;
            }
            return false;
        }

        public void add(int data){
            Node newNode = new Node(data);
            if(head == null && tail == null){
                head = tail = newNode;
                return;
            }
            tail.next = newNode;
            newNode.next = null;
            tail = newNode;
        }

        public int remove(){
            if(isEmpty()){
                System.out.println("Queue is already Empty");
                return -1;
            }
            int value = head.data;
            head = head.next;
            return value;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("Queue is already Empty so nothing to peek");
                return -1;
            }
            int value = head.data;
            return value;
        }

    }

    public static void main(String[] args) {
        Queue linearList = new Queue();

        linearList.add(1);
        linearList.add(2);
        linearList.add(3);

        while (!linearList.isEmpty()) {
            System.out.println(linearList.remove());
        }

        System.out.println(linearList.isEmpty());
    }
}
