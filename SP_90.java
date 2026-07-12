public class SP_90 {
    public static void Binary_Num(int n, String mo, int last_place){
        if(n == 0){
            System.out.println(mo);
            return;
        }

        Binary_Num(n-1, mo+"0", 0);
        if(last_place == 0){
            Binary_Num(n-1, mo+"1", 1);
        }
    }

    public static void main(String[] args) {
        String mo = "";
        Binary_Num(3,mo,0);
    }
}
