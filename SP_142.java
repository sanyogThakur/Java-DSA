import java.util.*;

public class SP_142 {

    public static void calculate_span(int todaysPrice[], int span[]){
        span[0] = 1;
        Stack<Integer> box1 = new Stack<>();
        box1.push(0);

        for(int i=1;i<=todaysPrice.length-1;i++){

            while (!box1.isEmpty() && (todaysPrice[box1.peek()] <= todaysPrice[i])) {
                box1.pop();              //previous value           //today's value
            }

            //case-1 My stack got empty
            if(box1.isEmpty()){
                span[i] = i+1;
            }else{
                int current_day_span = i - box1.peek();
                span[i] = current_day_span;
            }

            box1.push(i);
        }


    }

    public static void main(String[] args) {
        int stock[] = {100,80,60,70,60,85,100};
        int span[] = new int[stock.length];

        calculate_span(stock, span);

        //only printing elements 
        for(int i=0;i<=span.length-1;i++){
            System.out.print(span[i]+" ");
        }

    }
}