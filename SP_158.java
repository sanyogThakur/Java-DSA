import java.util.*;

public class SP_158 {

    public static class Stack {

        protected static Deque<Integer> Deq = new LinkedList<>();

        public static void push(int data){
            Deq.addLast(data);
        }

        public static int pop(){
            return Deq.removeLast();
        }

        public static int peek(){
            return Deq.getLast();
        }
        
    }

    public static void main(String[] args) {
        Stack s1 = new Stack();

        s1.push(1);
        s1.push(2);
        s1.push(3);

        System.out.println(s1.peek());
        System.out.println();

        System.out.println(s1.pop());
        System.out.println(s1.pop());
        System.out.println(s1.pop());
        
    }
}
