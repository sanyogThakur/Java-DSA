import java.util.Stack;

public class SP_178 {

    public static void AsteroidCollision(int a[]){
        int n = a.length;
        Stack<Integer> box = new Stack<>();

        for(int i=0;i<n;i++){
            int current = a[i];

            //Collision Case
            if(current < 0){
                if(box.isEmpty() || box.peek() < 0){
                    box.push(current);
                    continue;
                }

                //Actual Collision
                while(!box.isEmpty() && box.peek() <= Math.abs(current)){
                    int element = box.pop();
                    if(element == Math.abs(current)){
                        break;
                    }
                    if(box.isEmpty()){
                        box.push(current);
                        break;
                    }
                }
            }else{
                box.push(current);
            }
        }
        Stack<Integer> box2 = new Stack<>();

        while(!box.isEmpty()){
            box2.push(box.pop());
        }

        while(!box2.isEmpty()){
            System.out.print(box2.pop());
            
            if(!box2.isEmpty()){
                System.out.print(",");
            }
        }
    }

    public static void main(String[] args){
        int arr[] = {4,7,1,1,2,-3,-7,17,15,-18,-19};

        AsteroidCollision(arr);
    }
}
