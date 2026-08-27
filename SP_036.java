public class SP_036{

    public static int Ans(int a[],int key) {
        for(int i=0;i<a.length;i++){
            if(a[i]==key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int key=10;
        int number[] = {1,2,3,4,5,6,7,8,9,10};

        int index = Ans(number,key);

        if(index == -1){
            System.out.println("Not Found Key");
        }else{
            System.out.println("Key "+key+" Found At Index "+index);
        }
    }
}