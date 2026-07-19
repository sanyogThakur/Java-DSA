import java.util.*;

public class SP_154 {

    public static class Queue{
        protected Stack<Integer> s1 = new Stack<>();
        protected Stack<Integer> s2 = new Stack<>();

        public boolean isEmpty(){
            return s1.isEmpty();
        }

        public int remove(){
            if(s1.isEmpty()){
                System.out.println("The Queue is Empty");
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int value = s2.pop();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return value;
        }

        public int peek(){
            if(s1.isEmpty()){
                System.out.println("The Queue is Empty");
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int value = s2.peek();

            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }

            return value;
        }

        public void add(int data){
            s1.push(data);
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);

        System.out.println(q.remove());
        System.out.println(q.peek());
        System.out.println();

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}
