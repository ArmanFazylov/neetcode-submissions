/*
    building on top of brute force, precompute prefixMaxLeft
    and suffixMaxRight, compute for each pillar

    input
    [0,2,0,3,1,0,1,3,2,1]

    prefixMaxLeft
    [0,0,2,2,3,3,3,3,3,3]

    suffixMaxRight
    [,1,1]

    time: O(n), space: O(n)

*/
class Solution {
    public int trap(int[] height) {
        // edge case:
        if (height == null || height.length < 3) return 0;

        int total = 0;
        
        // at position i, we compute maxtoleft of i
        int[] prefixMaxLeft = new int[height.length];
        prefixMaxLeft[0] = 0;
        for (int i = 1; i < height.length; i++) {
            prefixMaxLeft[i] = Math.max(prefixMaxLeft[i - 1], height[i - 1]);
        }

        int[] suffixMaxRight = new int[height.length];
        suffixMaxRight[height.length - 1] = 0;
        for (int i = height.length - 2; i >= 0; i--) {
            suffixMaxRight[i] = Math.max(suffixMaxRight[i + 1], height[i + 1]);
        }

        for (int i = 0; i < height.length; i++) {
            // trapped water pillar is still between two largest pillars around i
            // we take smaller of the 2 largest pillars
            int area = Math.min(prefixMaxLeft[i], suffixMaxRight[i]) - height[i];
            // since subtracting height could produce negative values
            if (area > 0) total += area;
        }

        return total;

    }
}
