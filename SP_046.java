public class SP_046 {

    public static int buy_sell_stocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxprofit = 0;

        for(int i=0;i<prices.length;i++){
            if(buyPrice < prices[i]){

                int profit = prices[i] - buyPrice;

                maxprofit = (maxprofit < profit) ? profit : maxprofit;

            }else{

                buyPrice = prices[i];
                
            }
        }
        return maxprofit;
    }

    public static void main(String[] args) {
        int prices[] = {7,1,5,3,6,4};
        int Ans = buy_sell_stocks(prices);

        System.out.println(Ans);
    }
}
