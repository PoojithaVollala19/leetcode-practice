// 1 ms | 93.8 MB
class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit=0,minprice=Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++)
        {
                minprice=Math.min(minprice,prices[i]);
                maxprofit=Math.max(maxprofit,prices[i]-minprice);
        }
        return maxprofit;
    }
}