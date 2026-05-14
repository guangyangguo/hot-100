package tanxinsuanfa;

public class maigupiaodezuijiashiji {

    public static void main(String[] args) {
        int[] prices = {7,1,5,3,6,4};
        System.out.println(maxProfit(prices));
    }


    public static int maxProfit(int[] prices){
        int minprice = prices[0];
        int maxprofit = 0;
        for (int i = 1; i < prices.length; i++) {
            int tempprice = prices[i] - minprice;
            //有新的最低价格出现，则更新最低价格
            if (tempprice < 0){
                minprice = prices[i];
            }else{
                int tempprofit = prices[i] - minprice;
                if (tempprofit > maxprofit){
                    maxprofit = tempprofit;
                }
            }
        }
        return maxprofit;
    }


    public static int maxProfit1(int[] prices){
        int minprice = prices[0];
        int maxprofit = 0;
        for (int i = 1; i < prices.length; i++) {
            // 先计算当前可能获得的最大利润
            if (prices[i] - minprice > maxprofit) {
                maxprofit = prices[i] - minprice;
            }
            // 再更新到目前为止的最低价格
            if (prices[i] < minprice) {
                minprice = prices[i];
            }
        }
        return maxprofit;
    }

}

