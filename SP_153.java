import java.util.*;

public class SP_153 {

    public static class Queue{
        protected static Stack<Integer> s1 = new Stack<>();
        protected static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty(){
            return s1.isEmpty();
        }

        public static void add(int data){
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }

            s1.push(data);

            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }

        public static int remove(){
            if(s1.isEmpty()){
                System.out.println("Stack is Empty");
                return -1;
            }
            int top = s1.pop();
            return top;
        }

        public static int peek(){
            if(s1.isEmpty()){
                System.out.println("Stack is Empty");
                return -1;
            }
            int top = s1.peek();
            return top;
        }
        
    }

    public static void main(String[] args) {
        Queue q = new Queue();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q.peek());

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }

        System.out.println(q.isEmpty());
    }
}
