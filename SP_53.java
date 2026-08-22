public class SP_53 {

    public static void insertion_sort(int a[]) {
        
        for(int i=1;i<a.length;i++){
            int current = a[i];

            int j=i-1;
            while (j>=0 && current < a[j]){
                //Shifing Big Element In Last/Right
                a[j+1] = a[j];
                j--;
            }
                a[j+1] = current;
        }

    }
    
    public static void main(String[] args) {
        int number[] = {7,8,3,1,2};

        insertion_sort(number);

        for(int i=0;i<number.length;i++){
            System.out.print(number[i]);
        }
    }
}
