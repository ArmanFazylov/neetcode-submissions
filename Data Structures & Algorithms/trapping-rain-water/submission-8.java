class Solution {
    // repeat
    public int trap(int[] height) {
        if (height == null || height.length < 3) return 0;
        int maxL = height[0];
        int maxR = height[height.length - 1];
        int l = 0;
        int r = height.length - 1;
        int res = 0;

        while (l < r) {
            if (maxL < maxR) { //all bound by left side
                l++;
                maxL = Math.max(maxL, height[l]);
                res += maxL - height[l];
            } else {
                r--;
                maxR = Math.max(maxR, height[r]);
                res += maxR - height[r];
            }
        }

        return res;
    }
}
