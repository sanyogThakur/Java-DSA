public class SP_037 {

    public static int Ans(int a[],int b) {
        for(int i=0;i<a.length;i++){

            if(a[i] > b){
                b = a[i];
            }
        }
        return b;
    }
    public static void main(String[] args) {
        int largest[] = {1,2,5,7,9,6,4,53,6,5};
        int big_num = Integer.MIN_VALUE;

        int Final_Ans=Ans(largest, big_num);

        System.out.println("The Largest Element in Array Is : "+Final_Ans);

    }
}
