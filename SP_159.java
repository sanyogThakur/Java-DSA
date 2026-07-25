import java.util.*;

public class SP_159 {

    public static class Queue{

        protected static Deque<Integer> Deq = new LinkedList<>();

        public static void add(int data){
            Deq.addLast(data);
        }

        public static int remove(){
            return Deq.removeFirst();
        }

        public static int peek(){
            return Deq.getFirst();
        }

    }

    public static void main(String[] args) {
        Queue q1 = new Queue();
        q1.add(1);
        q1.add(2);
        q1.add(3);

        System.out.println(q1.peek());
        System.out.println();

        System.out.println(q1.remove());
        System.out.println(q1.remove());
        System.out.println(q1.remove());
    }
}




