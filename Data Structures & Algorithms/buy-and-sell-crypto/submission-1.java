class Solution {
    public int maxProfit(int[] prices) {
        // edge case
        if (prices.length <= 1) return 0;
        
        int l = 0;
        int r = 0;
        int maxProfit = 0;

        while (l < prices.length) {
            r = l + 1;
            while (r < prices.length) {
                int dif = prices[r] - prices[l];
                if (dif > 0) {
                    maxProfit = Math.max(maxProfit, dif);
                    r++;
                } else {
                    break;
                }
            }
            l++;
        }

        return maxProfit;
    }
}
