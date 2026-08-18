public class SP_49 {

    public static int buy_sell_stock_infinit_transaction(int a[]){
        int total_profit = 0;

        for(int i=0;i<a.length-1;i++){
            //Standing on current Day seeing One Day further That Price go Up then Calculate Profit if not then Dont Calculate Profit 
            if(a[i] < a[i+1]){
                int profit = a[i+1] - a[i];
                total_profit +=profit;
            }
        }
        return total_profit;
    }

    public static void main(String[] args) {
        int array[] = {60,30,40,50,45,30,55,35,10};

        System.out.println(buy_sell_stock_infinit_transaction(array));
    }
}
