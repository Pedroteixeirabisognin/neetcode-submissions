class Solution {
    public int maxProfit(int[] prices) {
        
        int bestProfit = 0;
        int buy = prices[0];
        int sell = 0;

        for(int i = 1; i < prices.length; i++){
            if(buy > prices[i] ){
                buy = prices[i]; 
            }

            int profit = prices[i] - buy;

            if(bestProfit < profit){
                bestProfit = profit;
            }
        }

        return bestProfit;
    }
}
