public class SP_133 {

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

        public void NM(int n, int m){
            //corner case
            if(n == 0){
                return;
            }else if(m == 0){
                head = tail = null;
                return;
            }
            Node MP = head;
            int i = 1;

            while (MP != null) {
                
                if(i==m && MP.next != null){
                    int j = 1;
                    Node NP = MP.next;
                    while (NP != null && j != n) {
                        NP = NP.next;
                        j++;
                    }
                    if(NP == null){
                        MP.next = null;
                        MP = MP.next;
                        i=1;
                    }else{
                        MP.next = NP.next;
                        NP.next = null;
                        MP = MP.next;
                        i = 1;
                    }
                }else{
                    MP = MP.next;
                    i++;
                }

            }
        }

    }

    public static void main(String[] args) {

        LinkedList list1 = new LinkedList();
        list1.addlast(1);
        list1.addlast(2);
        list1.addlast(3);
        list1.addlast(4);
        list1.addlast(5);
        list1.addlast(6);
        list1.addlast(7);
        list1.addlast(8);

        int n=2;
        int m=0;
        list1.NM(n, m);
        list1.output();
    }
}
