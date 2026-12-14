// repeat
class Solution {
    public int trap(int[] height) {
        if (height == null || height.length < 3) return 0;
        
        int n = height.length;
        int[] prefixMax = new int[n];
        int[] suffixMax = new int[n];
        int res = 0;

        for (int i = 1; i < n; i++) {
            prefixMax[i] = Math.max(prefixMax[i - 1], height[i - 1]);
        }

        for (int i = n - 2; i >= 0; i--) {
            suffixMax[i] = Math.max(suffixMax[i + 1], height[i + 1]);
        }


        for (int i = 0; i <  n; i++) {
            int area = Math.min(prefixMax[i], suffixMax[i]) - height[i];
            if (area > 0) res += area;
        }

        return res;

    }
}
