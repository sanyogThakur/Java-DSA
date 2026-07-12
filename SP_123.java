import java.util.ArrayList;;

public class SP_123 {

    public static Boolean Finder(ArrayList <Integer> num, int target){
        for(int i=0;i<=num.size()-1;i++){
            for(int j=i+1;j<=num.size()-1;j++){
                if(num.get(i) + num.get(j) == target){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ArrayList <Integer> num = new ArrayList<>();
        num.add(1);
        num.add(2);
        num.add(3);
        num.add(4);
        num.add(5);
        num.add(6);

        System.out.print(Finder(num, 5));
    }
}
