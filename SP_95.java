public class SP_95 {

    public static void printarray(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    
    public static void mergeSort(int a[], int start, int end){

        if(start >= end){
            return;
        }

        int mid = start+(end-start)/2;

        //left
        mergeSort(a, start, mid);

        //right
        mergeSort(a, mid+1, end);

        //main merge function
        main_merge(a,start,mid,end);
    }

    public static void main_merge(int a[], int start, int mid, int end){

        int temp[] = new int[end-start+1];  

        int i = start;
        int j = mid+1;
        int k = 0;

        // until in both array have elements
        while (i <= mid && j <= end) {
            if(a[i] > a[j]){
                temp[k] = a[j];
                k++;
                j++;
            }else{
                temp[k] = a[i];
                k++;
                i++;
            }
        }

        // left elements remains then 
        while (i <= mid) {
            temp[k] = a[i];
            k++;
            i++;
        }

        // right elements remains 
        while (j<=end) {
            temp[k] = a[j];
            k++;
            j++;
        }

        //copying values from temparary array to main array
        for(k=0, i=start;k<temp.length; k++, i++){
            a[i] = temp[k];
        }

    }

    public static void main(String[] args) {
        int number[] = {1,4,5,3,8,2,9,10};
        mergeSort(number, 0, number.length-1);
        printarray(number);
    }
}