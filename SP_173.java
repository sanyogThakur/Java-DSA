import java.util.*;

public class SP_173{

    public static class miniStack{
        
        public Stack<Long> box = new Stack<>();
        public long minimum = Long.MAX_VALUE;

        public void push(long data){
            if(box.isEmpty()){
                minimum = data;
                box.push(data);
                return;
            }
            if(data < minimum){
                long newValue = 2*data - minimum;
                minimum = data;
                box.push(newValue);
                return;
            }
            box.push(data);
        }

        public long peek(){
            if(box.isEmpty()){
                System.out.println("The Stack Is Empty");
                return -1;
            }
            if(box.peek() < minimum){
                return minimum;
            }
            return box.peek();
        }

        public long pop(){
            if(box.isEmpty()){
                System.out.println("Nothing To Pop");
                return -1;
            }
            if(box.peek() < minimum){
                long codedValue = box.pop();
                long actualValue = minimum;
                long prevMin = 2*minimum - codedValue;
                minimum = prevMin;
                return actualValue;        
            }
            return box.pop();
        }

        public long getMin(){
            return minimum;
        }

}
    public static void main(String[] args) {
        miniStack box = new miniStack();

        box.push(12);
        box.push(15);
        box.push(10);
        System.out.println(box.getMin());
        System.out.println(box.pop());
        System.out.println(box.peek());
        System.out.println(box.getMin());
    }
}