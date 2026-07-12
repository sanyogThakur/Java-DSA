import java.util.ArrayList;

public class SP_124 {

    public static Boolean Finder(ArrayList <Integer> num, int target){
        int LP = 0;
        int RP = num.size()-1;

        while (LP < RP) {
            if(num.get(LP) + num.get(RP) == target){
                return true;
            }
            else if(num.get(LP) + num.get(RP) < target){
                LP++;
            }else{
                RP--;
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

        System.out.println(Finder(num, 5));
    }
}
