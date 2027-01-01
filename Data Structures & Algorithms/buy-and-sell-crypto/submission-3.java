class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) return 0;
        int lowest = 0;
        int r = 1;
        int max = 0;
        while (r < prices.length) {
            int diff = prices[r] - prices[lowest];
            max = Math.max(max, diff);
            if (prices[r] < prices[lowest]) {
                lowest = r;
            }
            r++;
        }
        return max;
    }
}
