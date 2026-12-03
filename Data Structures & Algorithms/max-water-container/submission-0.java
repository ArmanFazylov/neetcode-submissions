// time: O(n), space: O(1)
class Solution {
    public int maxArea(int[] heights) {
        // edge case
        if (heights == null || heights.length == 0) 
            return 0;
        int max = -1;

        int l = 0;
        int r = heights.length - 1;

        while (l < r) {
            int area = (r - l) * Math.min(heights[l], heights[r]);
            max = Math.max(max, area);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return max;
    }
}
