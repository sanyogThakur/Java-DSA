import java.util.*;

public class SP_157{

    public static void Qreverse(Queue<Integer> q){
        Stack<Integer> box = new Stack<>();

        while (!q.isEmpty()) {
            box.push(q.remove());
        }

        while (!box.isEmpty()) {
            q.add(box.pop());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();

        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);

        Qreverse(q);

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}