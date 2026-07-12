public class SP_47{

    public static boolean Find_duclipate_values(int a[]){

        for(int i=0;i<a.length-1;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i] == a[j]){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int numbers[] = {1,2,3,1};

        System.out.println(Find_duclipate_values(numbers));
    }
}
