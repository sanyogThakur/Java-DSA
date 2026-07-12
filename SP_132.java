public class SP_132 {

    public static class LinkedList{

        public static class Node{
            int data;
            Node next;

            public Node(int data){
                this.data = data;
                this.next = null;
            }

        }

        public Node head;
        public Node tail;
        public int size = 0;

        public void addfirst(int data){
            //Step1 = create new node
            Node newNode = new Node(data);
            size++;

            //if first node is created then only this condition became's true
            if(head == null){
                head = tail = newNode;
                return;
            }

            //Step2 = Start Connecting Node to Another

            //my thing= head(startPoint) & tail(EndPoint) are title only & data, next is properties/variables which hold actual meaning of node 
            newNode.next = head;                           

            //Step3 = Shift head To newNode 
            head = newNode;
        }

        public void addlast(int data){
            //step1 = create new Node
            Node newNode = new Node(data);
            size++;

            //if first node is created then only this condition became's true
            if(head == null){
                head = tail = newNode;
                return;
            }

            //step2 = point old node to newNode
            tail.next = newNode;

            //step3 = shifting title of tail to new Node
            tail = newNode;
        }

        public void output(){
            Node temp = head;

            while (temp != null) {
                System.out.print(temp.data+"->");
                temp = temp.next;
            }
            System.out.println();
        }

        public void add(int idx, int data){
            if(idx == 0){
                addfirst(data);
            }

            Node newNode = new Node(data);
            size++;
            Node temp = head;
            int i=0;

            //Finding Previous idx of given idx
            while (i < idx-1) {
                temp = temp.next;
                i++;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        public static Integer Find_Intersection_1(Node list1_pointer, Node list2_pointer){
            Node temp1 = list1_pointer.next;
            Node temp2 = list2_pointer.next;

            if(list1_pointer == list2_pointer){
                return list1_pointer.data;
            }

            while(temp1 != null){
                while (temp2 != null) {
                    if(temp1 == temp2){
                        return temp1.data;
                    }
                    temp2 = temp2.next;
                }
                temp2 = list2_pointer.next;
                temp1 = temp1.next;
            }

            return null;
        }

        public static int Find_Intersection_2(LinkedList L1,LinkedList L2){
            //Find differencen btw L1 & L2
            int diff = Math.abs((L1.size - L2.size));
            Node P1 = L1.head;
            Node P2 = L2.head;

            //Setting pointer's to correct position if one of the LinkedList is unequal size 
            if(L1.size > L2.size){
                for(int i=1;i<=diff;i++){
                    P1 = P1.next;
                }
            }else if(L1.size < L2.size){
                for(int i=1;i<=diff;i++){
                    P2 = P2.next;
                }
            }

            // Traversing in both linkList Now
            while (P1 != null) {
                if(P1==P2){
                    return P1.data;
                }
                P1 = P1.next;
                P2 = P2.next;
            }

            return -1;
        }

    }

    public static void main(String[] args) {

        // Method-1 code //

            // LinkedList.Node common = new LinkedList.Node(30);
            // common.next = new LinkedList.Node(40);
            // common.next.next = new LinkedList.Node(50);

            // LinkedList.Node list1 = new LinkedList.Node(10);
            // list1.next = new LinkedList.Node(20);
            // list1.next.next = common;

            // LinkedList.Node list2 = new LinkedList.Node(5);
            // list2.next = new LinkedList.Node(15);
            // list2.next.next = common;

            // System.out.println(LinkedList.Find_Intersection(list1, list2));

        // Method-2 code //

        LinkedList list1 = new LinkedList();
        list1.addlast(1);
        list1.addlast(2);
        list1.addlast(3);

        LinkedList list2 = new LinkedList();
        list2.addlast(4);
        list2.addlast(5);

        LinkedList list3 = new LinkedList();
        list3.addlast(6);
        list3.addlast(7);

        list1.tail.next = list3.head;   // Connecting list1 tail with list3 head
        list1.tail = list3.tail;        // Changing tail of list1
        list1.size += list3.size;       // Updating Size of list1

        list2.tail.next = list3.head;   // Connecting list2 tail with list3 head
        list2.tail = list3.tail;        // Changing tail of list2
        list2.size += list3.size;       // Updating size of list2

        System.out.println(LinkedList.Find_Intersection_2(list1, list2));

    }
}