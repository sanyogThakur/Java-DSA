public class SP_103 {

    //Striver Method
    public static void PowerFinder(int x){

        if((x & x-1) == 0){
            System.out.println("The Number "+x+" Is the Power Of 2");
        }
        else{
            System.out.println("The Given Number is Not Power of 2");
        }
    }

    public static void main(String[] args) {
        int n = 16;

        PowerFinder(n);
    }
}