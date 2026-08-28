public class SP_040 {

    public static void Pair_array(int a[]){
        for(int i=0;i<a.length-1;i++){
            for(int j=i+1;j<a.length;j++){
                System.out.print("("+a[i]+","+a[j]+")");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int number[] = {2,4,6,8,10};
        Pair_array(number);
    }
}
