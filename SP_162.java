import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class SP_162 {

    public static void kReverse(int key, Queue<Integer> q){
        Stack<Integer> box = new Stack<>();

        for(int i=1;i<=key;i++){
            box.push(q.remove());
        }

        while (!box.isEmpty()) {
            q.add(box.pop());
        }

        int size = q.size();
        for(int i=1;i<=size-key;i++){
            q.add(q.remove());
        }

    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.add(60);
        q.add(70);
        q.add(80);
        q.add(90);
        q.add(100);
        
        kReverse(3, q);

        while (!q.isEmpty()) {
            System.out.print(q.remove() + " ");
        }
    }
}
