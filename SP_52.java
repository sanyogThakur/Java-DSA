public class SP_52 {

    public static void selection_sort(int a[]) {

        for(int i=0;i<a.length-1;i++){
            int smallest = i;
            for(int j=i+1;j<a.length;j++){
                if(a[j] < a[smallest]){
                    smallest = j;
                }
            }
                int temp = a[i];
                a[i] = a[smallest];
                a[smallest] = temp;
        }
    }

    public static void main(String[] args) {
        int number[] = {5,4,1,2,3};

        selection_sort(number);

        for(int i=0;i<number.length;i++){
            System.out.print(number[i]);
        }
    }
}
