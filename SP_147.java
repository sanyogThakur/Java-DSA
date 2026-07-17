public class SP_147 {

    public static class LinkedList{

        public static class Node{
            char data;
            Node next;

            public Node(char data){
                this.data = data;
                this.next = null;
            }
        }

        public Node head;
        public Node tail;
        public int size = 0;

        public void addfirst(char data){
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

        public void addlast(char data){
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

        public void add(int idx, char data){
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

        public Boolean Palindrome(){
            if(size == 0){
                System.out.println("The Given LinkedList is Palindrome");
                return true;
            }

            Node slow_pointer = head;
            Node fast_pointer = head.next;

            //finding mid Node
            while (fast_pointer != null && fast_pointer.next != null) {
                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next.next;
            }

            Node head2 = slow_pointer.next;

            //reverse second half
            Node prev = null;
            Node curr = head2;
            Node Next;

            while (curr != null) {
                Next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = Next;
            }

            //check for palindrome
            Node iterater_first = head;
            Node iterater_second = prev; 
            while (iterater_second != null) {
                if(iterater_first.data != iterater_second.data){
                    return false;
                }
                iterater_first = iterater_first.next;
                iterater_second = iterater_second.next;
            }

            return true;
        }
    }
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();

        ll.addlast('A');
        ll.addlast('B');
        ll.addlast('C');
        ll.addlast('B');
        ll.addlast('A');

        System.out.println(ll.Palindrome());
    }
}
