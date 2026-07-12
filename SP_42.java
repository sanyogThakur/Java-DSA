public class SP_42 {

    public static int Max_Subarray(int a[]){

        int sum = 0;
        int Max_sum = Integer.MIN_VALUE; 

        for(int i=0;i<a.length;i++){
            for(int j=i;j<a.length;j++){
                sum = 0;
                for(int k=i;k<=j;k++){
                    sum += a[k];
                }
                if(Max_sum < sum){
                    Max_sum = sum;
                }
            }
        }
        return Max_sum;
    }

    public static void main(String[] args) {
        int number[]={1,-2,6,-1,3};

        int Ans=Max_Subarray(number);

        System.out.println(Ans);
    }
}
