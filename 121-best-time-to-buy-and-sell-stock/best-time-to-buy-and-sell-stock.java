class Solution {
    public int maxProfit(int[] prices) {
        int minprice = Integer.MAX_VALUE;
        int maxprofit = 0;
        for(int p:prices){
            minprice = Math.min(minprice,p);
            int profit = p-minprice;
            if(profit>maxprofit) maxprofit = profit;
        }
        return maxprofit;
        
    }
}