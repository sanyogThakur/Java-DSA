public class SP_165 {

    public static class Queue{
        protected int arr[];
        protected int start = -1;
        protected int end = -1;
        protected int size = 0;

        Queue(int n){
            arr = new int[n];
        }

        public boolean isfull(){
            return size == arr.length;
        }

        public boolean isempty(){
            return size == 0;
        }

        //add operation 
        public void add(int data){
            if(isfull()){
                System.out.println("Queue is Full");
                return;
            }
            else if(start == -1 && end == -1){
                start++;
                end++;
                size++;
                arr[end] = data;
                return;
            }
            end = (end + 1) % arr.length;
            arr[end] = data;
            size++;
        }

        public int remove(){
            if(isempty()){
                System.out.println("Queue is Empty Already");
                return -1;
            }else if(start == end){
                int element = arr[start];
                start = -1;
                end = -1;
                size--;
                return element;
            }

            int element = arr[start];
            start = (start + 1) % arr.length;
            size--;
            return element;
        }

        public int peek(){
            if(isempty()){
                System.out.println("Queue is Empty Already");
                return -1;
            }
            return arr[start];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q.isfull());

        System.out.println("Top: " +q.peek());
        System.out.println();

        System.out.println("remove: "+q.remove());

        while (!q.isempty()) {
            System.out.println(q.remove());
        }
    }
}
