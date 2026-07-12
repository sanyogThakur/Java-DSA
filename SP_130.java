public class SP_130{

    public static class LinkedList{

        public static class Node{
            int data;
            Node next;

            public Node(int data){
                this.data = data;
                this.next = null;
            }

        }

        public static Node head;
        public static Node tail;
        public static int size = 0;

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

        public int Rfirst(){
            if(size == 0){
                System.out.println("There is no Data to remove");
                return Integer.MIN_VALUE;
            }else if(size == 1){
                int val = head.data;
                head = tail = null;
                size = 0;
                return val;
            }
            int val = head.data;
            head = head.next;
            size--;
            return val;
        }

        public int Rlast(){

            if(size == 0){
                System.out.println("There is no Data to remove");
                return Integer.MIN_VALUE;
            }else if(size == 1){
                int val = head.data;
                head = tail = null;
                size = 0;
                return val;
            }

            Node Prev = head;
            //Finding Previous Node Before Tail Node
            for(int i=0;i<size-2;i++){
                Prev = Prev.next;
            }

            int val = Prev.next.data;
            tail = Prev;
            Prev.next = null;
            size--;
            return val;
        }

        public int itreSearch(int key){
            Node Temp = head;
            int i=0;

            while (Temp != null) {
                if(key == Temp.data){
                    return i;
                }
                Temp = Temp.next;
                i++;
            }
            return -1;
        }

        public int recSearch(int key){
            return helper(head, key);
        }

        public int helper(Node head, int key){
            if(head == null){
                return -1;
            }

            if(head.data == key){
                return 0;
            }

            int idx = helper(head.next, key);

            if(idx == -1){
                return -1;
            }

            return idx+1;
        }

        public void reverse(){

            if(head == null){
                System.out.println("Linked list is empty");
                return;
            }

            Node prev = null;
            Node curr = tail = head;   //setting tail first  
            Node next;

            while(curr != null){
                next = curr.next;      
                curr.next = prev;
                prev = curr;
                curr = next;
                }
            head = prev;
        }

        public void Nthremove_End(int n){
            int i = 1;
            int limit = size - n;
            Node prev = head;

            //if head we have remove 
            if(n == size){
                head = head.next; 
                return;
            }

            //Finding Previous Node of Nth from End
            while (i < limit) {
                prev = prev.next;
                i++;
            }

            prev.next = (prev.next).next;
        }

        public boolean Palindrom(){
            //special case
            if((head == null) || (head.next == null)){
                return true;
            }

            //step1 - Find mid of LL
            Node mid = midFinder(head);

            //step2 - Reverse(linking element from backward not actualy reverse) the right part (mid to end)
            Node prev = null;
            Node curNode = mid;
            Node next;
            
            while(curNode != null){
                next = curNode.next;
                curNode.next = prev;
                prev = curNode;
                curNode = next;
            }

            //step3 - compare both left and right part's to palindrome
            Node Left = head;
            Node Right = tail;

            while (Right != null) {
                if(Left.data != Right.data){
                    return false;
                }
                Left = Left.next;
                Right = Right.next;
            }

            return true;
        }

        public Node midFinder(Node head){

            Node slow_pointer = head;
            Node fast_pointer = head;

            while((fast_pointer != null) && (fast_pointer.next != null)){
                slow_pointer = slow_pointer.next;       //1+
                fast_pointer = fast_pointer.next.next;  //2+
            }
            return slow_pointer;
        }

        public static Boolean isCycle(){
            Node slow_pointer = head;
            Node fast_pointer = head;

            while ((fast_pointer != null) && (fast_pointer.next != null)) {
                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next.next;

                if(slow_pointer == fast_pointer){
                    return true;
                }
            }

            return false;
        }

        public static void Rcycle(){

            Node slow_pointer = head;
            Node fast_pointer = head;
            boolean flag = false; 
            Node Previous_node = null;

            // checking for cycle
            while (fast_pointer != null && fast_pointer.next != null) {
                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next.next;

                if(slow_pointer == fast_pointer){
                    flag = true;
                    break;
                }
            }


            if(flag == false){
                System.out.println("Linked List Don't Have Cycle");
                return;
            }

            slow_pointer = head;

            while(slow_pointer != fast_pointer){

                //saving first previous node
                Previous_node = fast_pointer;

                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next;
            }

            Previous_node.next = null;
        } 

        private Node midOFmerge(Node head){
            Node slow_pointer = head;
            Node fast_pointer = head.next;

            while ((fast_pointer != null) && (fast_pointer.next != null)) {
                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next.next;
            }

            return slow_pointer;
        }

        private Node Main_Merge(Node Left_part, Node Right_part){

            Node dummy_node = new Node(-1); 
            Node Temp = dummy_node;

            while ((Left_part != null) && (Right_part != null)) {

                if(Left_part.data <= Right_part.data){
                    Temp.next = Left_part;
                    Left_part = Left_part.next;
                    Temp = Temp.next;
                }else{
                    Temp.next = Right_part;
                    Right_part = Right_part.next;
                    Temp = Temp.next;
                }

            }

            // Fill remaining Element For Both Part

            //Left
            while (Left_part != null) {
                Temp.next = Left_part;
                Left_part = Left_part.next;
                Temp = Temp.next;
            }

            //Right 
            while (Right_part != null) {
                Temp.next = Right_part;
                Right_part = Right_part.next;
                Temp = Temp.next;
            }

            //removing first Node (-1)
            return dummy_node.next;
        }

        public Node MergeSort(Node head){
            // Base Case or Unique Case
            if(head == null || head.next == null){
                return head;
            }

            //Step1 Find Mid 
            Node Mid = midOFmerge(head);

            //Step2 Divide Left & Right Part For Further Process

                // The right head we have created & left head is our parameter which we enter
            Node right_head = Mid.next;
            Mid.next = null;

                // Main Sorting Process For Both Part
            Node newLeft = MergeSort(head);
            Node newRight = MergeSort(right_head);

            //Step3 Now Again Merging Process 

            return Main_Merge(newLeft, newRight);
        }

        public void Zig_Zag(){
            //step-1 :Find Mid  
            Node slow_pointer = head;
            Node fast_pointer = head.next;
            Node mid = null;

            while (fast_pointer != null && fast_pointer.next != null) {
                slow_pointer = slow_pointer.next;
                fast_pointer = fast_pointer.next.next;
            }

            mid = slow_pointer;
            Node curr = mid.next;
            mid.next = null;

            //step-2 :reverse the second half 
            Node prev = null;
            Node next;

            while (curr != null) {
                next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }

            //step-3 :alternate merging
            Node LH = head;   // left Head
            Node RH = prev;   // Right Head
            Node LN;          // Left Next
            Node RN;          // Right Next

            while (LH != null && RH != null) {
                LN = LH.next;
                LH.next = RH;
                RN = RH.next;
                RH.next = LN;

                LH = LN;
                RH = RN;
            }
        }

    }

    public static void main(String[] args) {
        
                // isCycle Main Code

        // LinkedList ll = new LinkedList();
        // LinkedList.head = new LinkedList.Node(1);
        // LinkedList.head.next = new LinkedList.Node(2);
        // LinkedList.head.next.next = new LinkedList.Node(3);
        // LinkedList.head.next.next.next = new LinkedList.Node(4);
        // LinkedList.head.next.next.next.next = LinkedList.head.next;
        // System.out.println(LinkedList.isCycle());

                // isCycle Code End//


                // This Part Of Code is to remove Cycle //

        // LinkedList.Rcycle();
        // System.out.println(LinkedList.isCycle());

                // Rcycle Code //


                // Merge Sort Code //
            
            // LinkedList ll = new LinkedList();
            // ll.addfirst(1);
            // ll.addfirst(2);
            // ll.addfirst(3);
            // ll.addfirst(4);
            // ll.addfirst(5);

            // ll.output();

            // //Changing Head Value or We Can Say It Re-assigning because function is returning a Node 
            // ll.head = ll.MergeSort(ll.head);

            // ll.output();

                // Merge Sort Code End //


                // Zig-Zag code //
            
            LinkedList ll = new LinkedList();
            ll.addfirst(1);
            ll.addfirst(2);
            ll.addfirst(3);
            ll.addfirst(4);
            ll.addfirst(5);

            ll.Zig_Zag();

            ll.output();
    }
}