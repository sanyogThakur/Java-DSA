public class SP_48 {

    public static int buy_sell_stock(int prices[]){
        int minprice =prices[0];
        int maxprofit = 0;

        for(int i=1;i<prices.length;i++){
            //buying min
            minprice = Math.min(minprice, prices[i]);
            //selling max
            maxprofit = Math.max(maxprofit, prices[i] - minprice);
        }
        return maxprofit;
    }

    public static void main(String[] args) {
        int prices[] = {60,30,40,15,45,35,55,35,10};

        System.out.println(buy_sell_stock(prices));
    }
}
