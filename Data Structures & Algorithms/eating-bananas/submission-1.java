class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxP = 0;
        for(int i : piles) {
            maxP = Math.max(maxP, i);
        }

        int l = 1;
        int r = maxP;
        while (l <= r) {
            int midK = l + (r - l) / 2;
            int hours = 0;
            for (int i = 0; i < piles.length; i++) {
                hours += Math.ceil((double) piles[i] / midK);
            }
            // have room to decrease K
            if (hours <= h) {
                r = midK - 1;
            // don't have room, increase K to decrease hours    
            } else {
                l = midK + 1;
            }
        }
        return l;
    }
}
