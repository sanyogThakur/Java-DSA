import java.util.*;

public class Pair{
    int value;
    int min;
    Pair(int value, int min){
        this.value = value;
        this.min = min;
    }
}

public class SP_172 {

    public static int minimum(Stack<Pair> box, int value){
        if(box.isEmpty()){
            return value;
        }else{
            return (value < box.peek().min) ? value : box.peek().min;
        }
    }

    public static int getMin(Stack<Pair> box){
        int minimum = box.peek().min;
        return minimum;
    }

    public static void main(String[] args) {
        Stack<Pair> box = new Stack<>();
        box.push(new Pair(12, minimum(box,12)));
        box.push(new Pair(15, minimum(box,15)));
        box.push(new Pair(10, minimum(box,10)));
        System.out.println(getMin(box));
        box.pop();
        System.out.println(box.peek().value);
        System.out.println(getMin(box));
    }
}
