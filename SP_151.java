import java.util.Queue;

public class SP_151 {

    static class Queue{
        static int arr[];
        static int size;
        static int front;
        static int rear;

        Queue(int n){
            arr = new int[n];
            size = n;
            front = -1;
            rear = -1;
        }
        public boolean isEmpty(){
            if(rear == -1 && front == -1){
                return true;
            }
            return false;
        }



        public void add(int data){
            if(rear+1 == front){
                System.out.println("Queue is Full");
            }
            if(front == -1){
                front = 0;
            }
            rear = (rear+1)%size;
            arr[rear] = data;
        }

        public int remove(){
            if(isEmpty()){
                System.out.println("The Queue is Empty Already");
                return -1;
            }
            if(front == rear){
                front = rear = -1;
                return -1;
            }
            int element = arr[front];
            front = (front+1)%size;
            return element;
        }

        public int peek(){
            if(isEmpty()){
                System.out.println("The Queue is Empty Already");
                return -1;
            }
            int element = arr[front];
            return element;
        }

    }

    public static void main(String[] args) {
        Queue linearList = new Queue(5);

        linearList.add(1);
        linearList.add(2);
        linearList.add(3);
        linearList.add(4);
        linearList.add(5);

        System.out.println(linearList.remove());
        System.out.println(linearList.remove());
        linearList.add(6);
        linearList.add(7);

        while (!linearList.isEmpty()) {
            int data = linearList.remove();
            System.out.println(data);
        }

        System.out.println(linearList.isEmpty());
    }
}
