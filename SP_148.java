import java.util.*;

public class SP_148 {
    public static void main(String[] args) {

                    //My own Logic

            // Stack<String> box = new Stack<>();

            // String path = "/home/apnaCollege/username/..";

            // for(int i=0;i<path.length();i++){
            //     if(path.charAt(i) == '.' && i != path.length()-1 && path.charAt(i+1) == '.'){
            //         box.pop();
            //         continue;
            //     }
            //     if(path.charAt(i) == '/'){
            //         continue;
            //     }
            //     if(path.charAt(i) == '.'){
            //         continue;
            //     }
            //     String Temp = "";
            //     while(i != path.length()-1 && path.charAt(i) != '/'){
            //         Temp += path.charAt(i);
            //         i++;
            //     }
            //     box.push(Temp);
            // }

            // Stack<String> box2 = new Stack<>();

            // while(!box.isEmpty()){
            //     String Temp = box.peek();
            //     box.pop();
            //     box2.push(Temp);
            // }

            // while(!box2.isEmpty()){
            //     String Temp = box2.peek();
            //     box2.pop();
            //     System.out.print("/"+Temp);
            // }

                //End

    
                //chatGpt Logic
        Stack<String> box = new Stack<>();

        String path = "/home/apnaCollege/username/..";

        String[] paths = path.split("/");

        int i=0;
        while(i < paths.length){

            if(paths[i].equals("") || paths[i].equals(".")){
                i++;
                continue;
            }
            else if(paths[i].equals("..")){
                if(box.isEmpty()){
                    i++;
                    continue;
                }
                box.pop();
            }else{
                box.push(paths[i]);
            }

            i++;
        }

        Stack<String> box2 = new Stack<>();

            while(!box.isEmpty()){
                String Temp = box.peek();
                box.pop();
                box2.push(Temp);
            }

            while(!box2.isEmpty()){
                String Temp = box2.peek();
                box2.pop();
                System.out.print("/"+Temp);
            }
    }
}
