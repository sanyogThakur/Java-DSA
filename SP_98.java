public class SP_98 {

    public static void Printarr(String a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }

    public static void mergeSort(String words[], int si, int ei){
        //base case
        if(si>=ei){
            return;
        }

        int mid = (si+ei)/2;

        //left part
        mergeSort(words, si, mid);

        //right part 
        mergeSort(words, mid+1, ei);

        //main merge function
        merge(words, si, mid, ei);

        return;
    }

public static void merge(String words[], int si, int mid, int ei){

    int i = si;
    int j = mid + 1;
    int l = 0;

    String temp[] = new String[ei - si + 1];

    while(i <= mid && j <= ei){

        if(words[i].compareTo(words[j]) <= 0){
            temp[l++] = words[i++];
        } else {
            temp[l++] = words[j++];
        }
    }

    while(i <= mid){
        temp[l++] = words[i++];
    }

    while(j <= ei){
        temp[l++] = words[j++];
    }

    for(int x = 0; x < temp.length; x++){
        words[si++] = temp[x];
    }
}

    public static void main(String[] args) {
        String arr[] = {"sun","earth","mars","mercury"};

        mergeSort(arr, 0, arr.length-1);

        Printarr(arr);
    }
}
