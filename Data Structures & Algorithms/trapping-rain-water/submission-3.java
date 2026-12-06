class Solution {

    // repeat using prefix&suffix array
    public int trap(int[] height) {
        // edge case:
        if (height == null || height.length < 3) return 0;
        
        int n = height.length;
        int[] prefixMaxHeight = new int[n];
        int[] suffixMaxHeight = new int[n];
        int total = 0;

        prefixMaxHeight[0] = 0;
        for (int i = 1; i < n; i++) {
            prefixMaxHeight[i] = Math.max(prefixMaxHeight[i - 1], height[i - 1]);
        }

        suffixMaxHeight[n - 1] = 0;
        for (int i = n - 2; i >= 0; i--) {
            suffixMaxHeight[i] = Math.max(suffixMaxHeight[i + 1], height[i + 1]);
        }

        for (int i = 0; i < n; i++) {
            int area = Math.min(prefixMaxHeight[i], suffixMaxHeight[i]) - height[i];
            if (area > 0) total += area;
        }

        return total;
    }
}
