// 1 ms | 93.6 MB
class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0,minprice=Integer.MAX_VALUE,profit;
        for(int i=0;i<prices.length;i++)
        {
                minprice=Math.min(minprice,prices[i]);
                profit=prices[i]-minprice;
                maxprofit=Math.max(maxprofit,profit);
        }
        return maxprofit;
    }
}