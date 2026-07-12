public class SP_105 {

    public static void power_Set(int a[]){
        //To Find element's
        int n = a.length;
        //To Find Where Upto we have iterate
        int counter = 1 << n;

        //Main iteration
        for(int i=0;i<=counter-1;i++){
            int main_num = i;

            if(i==0){
                System.out.println("[]");
                continue;
                }

            System.out.print("[");
            
            for(int j=0;j<=n-1;j++){
                if(main_num == 0){
                    break;
                }
                if((main_num & 1) != 0){
                    System.out.print(a[j]+",");
                }
                
                main_num = main_num >> 1;
            }

            System.out.print("]");
            System.out.println();
        }
        
    }

    public static void main(String[] args) {
        power_Set(new int[]{1,2,3});
    }
}
