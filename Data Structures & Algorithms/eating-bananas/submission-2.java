// repeat
// time : O(log(n)*n), space?
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        if (piles == null || piles.length == 0) return 0;
        
        int max = 0;
        
        for (int i : piles) 
            max = Math.max(max, i);

        int l = 1;
        int r = max;
        int k = max;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            int hours = 0;
            for (int i = 0; i < piles.length; i++) {
                hours += Math.ceil((double) piles[i] / mid);
            }
            if (hours <= h) { // has potential to decrease k
                k = Math.min(k, mid);
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }

        return k;
    }
}
