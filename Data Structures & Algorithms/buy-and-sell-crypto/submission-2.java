class Solution {
    // time: O(n), space: O(1)
    public int maxProfit(int[] prices) {
        if (prices.length < 2) return 0;
        int maxP = 0;
        int l = 0;
        int r = 1;

        //if you discover a cheaper buying price, there is no reason to keep the previous, more expensive buying price for any future selling opportunity.
        while(r < prices.length) {
            if (prices[r] > prices[l]) {
                maxP = Math.max(maxP, prices[r] - prices[l]);
            } else {
                // found smaller buying price
                l = r;
            }
            r++;   
        }

        return maxP;
    }
}
