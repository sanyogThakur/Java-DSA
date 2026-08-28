public class SP_038 {

    public static int Binary_Search(int a[],int key){
        int start = 0;
        int end = a.length - 1 ;
        int mid = (start + end) / 2;

        while (start<=end) {
            if(a[mid]==key){
                return mid;
            }else if(a[mid] > key){
                end = mid-1;
                mid = (start + end) / 2;
            }else{
                start = mid+1;
                mid = (start +end)/2;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int number[] = {1,2,3,4,5,6,7,8,9,10,11,12};
        int key = 10;
        int Ans=Binary_Search(number, key);

        if(Ans == -1){
            System.out.println("The Given Key "+key+" Not Found in array");
        }else{
            System.out.println("The Given Key "+key+" Was Found in array At Index "+Ans);
        }
    }
}