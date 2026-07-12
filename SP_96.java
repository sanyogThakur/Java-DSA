// Striver

//remember in merge sort all element's first divide into single array element's then compare & arranage in right oder so firt downward by dividing then upward in right manner

//In quick sort while going downward each one element is place in right order in last dividing part only array is return

//we figure pivot right place then we sort left part (pivot-1) and right part (pivot+1) until there are more then 1 element

// public class SP_96 {

//     public static void printArray(int a[]){
//         for(int i=0; i<a.length;i++){
//             System.out.print(a[i] + " ");
//         }
//     }

//     public static void quickSort(int a[], int si, int ei){
//         if(si >= ei){
//             return;
//         }

//         int pivot_index = partition(a, si, ei);

//         // left
//         quickSort(a, si, pivot_index - 1);

//         // right
//         quickSort(a, pivot_index + 1, ei);
//     }

//     public static int partition(int a[], int si, int ei){

//         int pivot = a[si];
//         int i = si + 1;
//         int j = ei;

//         while(i <= j){

//             while(i <= ei && a[i] <= pivot){ //find which element is bigger then pivot and stop
//                 i++;
//             }

//             while(i <= j && a[j] > pivot){ //find which element is smaller then pivot and stop
//                 j--;
//             }

//             if(i < j){
//                 int temp = a[i];
//                 a[i] = a[j];
//                 a[j] = temp;
//                 i++;
//                 j--;
//             }
//         }

//         // pivot placement
//         int temp = a[si];
//         a[si] = a[j];
//         a[j] = temp;

//         return j;
//     }

//     public static void main(String[] args) {
//         int array[] = {6,5,8,1,2,9,4,10};
//         quickSort(array, 0, array.length-1);
//         printArray(array);
//     }
// }




// Apna college

public class SP_96{

    public static void PrintArray(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }

    public static void quickSort(int a[], int si, int ei){
        if(si>=ei){
            return;
        }

        int Pidx = mainquick_sort(a, si, ei);
        quickSort(a, si, Pidx-1);
        quickSort(a, Pidx+1, ei);
        return;
    }

    public static int mainquick_sort(int a[], int si, int ei){
        int pivot = a[ei];
        int swapper = si;

        // Here swapper as pointer were we want to replace element when we found lesser element then pivot, we are taking less elements only the other side of elements of array (bigger elements) will sort automatically

        for(int i=si;i<ei;i++){

            //inner swap
            if(a[i] <= pivot){
                int temp = a[i];
                a[i] = a[swapper];
                a[swapper] = temp;
                swapper++;
            }
        }
        //pivot swap
        a[ei] = a[swapper];
        a[swapper] = pivot;
        return swapper;
    }


    public static void main(String[] args) {
        int num[] = {5,1,2,6,9,7,3,10};

        quickSort(num, 0, num.length-1);
        PrintArray(num);
    }
}