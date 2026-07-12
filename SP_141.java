import java.util.*;

public class SP_141 {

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

    public static void Reverse_Stack(Stack<Integer> S){
        //base case
        if(S.isEmpty()){
            return;
        }

        int element = S.pop();
        Reverse_Stack(S);
        last_add(S, element);
        return;
    }

    public static void main(String[] args) {
        Stack <Integer> box1 = new Stack<>();
        box1.push(1);
        box1.push(2);
        box1.push(3);

        //before
        System.out.println("Before" + box1);

        Reverse_Stack(box1);
        System.out.println();

        //After
        System.out.println("After" + box1);
    }
}
