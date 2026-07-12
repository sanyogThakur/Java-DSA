import java.util.*;

public class SP_139 {

    public static void last_add(Stack<Integer> A, int element){
        //base case
        if(A.isEmpty()){
            A.push(element);
            return;
        }

        int temp = A.pop();
        last_add(A, element);
        A.push(temp);
        return;
    }

    public static void main(String[] args) {
        Stack <Integer> box1 = new Stack<>();
        box1.push(1);
        box1.push(2);
        box1.push(3);

        last_add(box1, 4);

        while (!box1.isEmpty()) {
            System.out.println(box1.pop());
        }
    }
}