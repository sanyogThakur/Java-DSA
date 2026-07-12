public class SP_131{

    public static class Doubly{
       
        public static class Node{
            int data;
            Node next;
            Node prev;

            Node(int data){
                this.data = data;
                this.next = null;
                this.prev = null;
            }
        }

        public static Node head;
        public static Node tail;
        public static int size=0;

        //create both (Add) function for doubly linked list.
        public void addfirst(int data){
            //Step-1 :creation of node 
            Node newNode = new Node(data);

            if(head == null){
                head = tail = newNode;
                newNode.prev = null;
                size++;
                return;
            }

            //Step-2 :start connecting newNode
            newNode.next = head;

            //step-3 :set Previous Node connection
            head.prev = newNode;

            //step-4 :Changing head Now
            head = newNode;
            size++;
        }

        public void addlast(int data){
            //step-1 :create newNode and writing base case
            Node newNode = new Node(data);

            if(head == null){
                head = tail = newNode;
                size++;
                return;
            }

            //step-2: connecting node
            tail.next = newNode;

            //step-3: setting previous node
            newNode.prev = tail;

            //step-4: Changing tail now
            tail = newNode;
            size++;
        }

        //create both (Remove) function for doubly linked list;
        public int Rfirst(){
            if(head == null){
                System.out.println("Linked List already empty");
                return -1;
            }else if(head.next == null){
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }

            int val = head.data;
            head = head.next;
            head.prev = null;
            size--;
            return val;
        }

        public int Rlast(){
            if(head == null){
                System.out.println("Linked List already empty");
                return -1;
            }else if(head.next == null){
                int val = head.data;
                head = tail = null;
                size--;
                return val;
            }

            int val = tail.data;
            tail = tail.prev;
            tail.next = null;
            size--;
            return val;
        }

        public void output(){
            Node Temp = head;

            while (Temp != null) {
                System.out.print(Temp.data+"->");
                Temp = Temp.next;
            }

            System.out.print("null");
            System.out.println();
        }

        public Node revers(){
            Node prev = null;
            Node curr = head;
            Node next;

            while (curr != null) {
                next = curr.next;
                curr.next = prev;
                curr.prev = next;
                prev = curr;
                curr = next;
            }

            return prev;
        }

    }
    public static void main(String[] args) {
        Doubly ll = new Doubly();

        ll.addfirst(3);
        ll.addfirst(2);
        ll.addfirst(1);
        ll.addlast(4);
        ll.addlast(5);
        ll.addlast(6);

        ll.output();

        ll.head = ll.revers();

        ll.output();
    }
}