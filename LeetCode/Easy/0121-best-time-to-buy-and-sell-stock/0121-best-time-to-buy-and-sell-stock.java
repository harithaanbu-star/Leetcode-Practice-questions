class Solution {
    public int maxProfit(int[] prices) {
        int pr=prices[0];
        int maxpr=0;
        for(int i=0;i<prices.length;i++){
            pr=Math.min(pr,prices[i]);
            maxpr=Math.max(maxpr,prices[i]-pr);
        }
        return maxpr;
    }
}