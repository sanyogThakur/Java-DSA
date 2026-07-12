import java.util.ArrayList;
import java.util.List;

public class SP_137 {

    public static class Stack{

        static ArrayList<Integer> List = new ArrayList<>();

        public Boolean isEmpty(){
            return List.size() == 0;
        }

        public void push(int element){
            List.add(element);
            return;
        }

        public void pop(){
            //corner case if Stack is empty
            if(isEmpty()){
                System.out.println("Stack Is Empty");
                return;
            }
            System.out.println(List.get(List.size()-1));
            List.remove(List.size()-1);
            return;
        }

        public int Peek(){
            //corner case if Stack is empty
            if(isEmpty()){
                System.out.println("Stack Is Empty");
                return -1;
            }
            return List.get(List.size()-1);
        }

    }

    public static void main(String[] args) {
        Stack obj1 = new Stack();

        obj1.push(1);
        obj1.push(2);
        obj1.push(3);

        obj1.pop();

        int a = obj1.Peek();
        System.out.println(a);
    }
}
