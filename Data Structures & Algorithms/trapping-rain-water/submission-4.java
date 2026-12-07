/*
    optimal solution using 4 pointers
    core idea: 
    track max L and max R
    if max L < max R
        we found tallest wall for left side
        it is more important than tallest wall (so far) on the right side
        for current L we can calculate how much water can be trapped between tallest wall on the left side and current L (so we are able to deal with left side for now)
    if max L >= R
        same logic for right side
      

*/
class Solution {
    
    public int trap(int[] height) {
        // edge case:
        if (height == null || height.length < 3) return 0;

        int l = 0;
        int maxL = height[l];

        int r = height.length - 1;
        int maxR = height[r];

        int total = 0;

        while (l <= r) {
            // deal with left side
            if (maxL < maxR) {
                if (height[l] > maxL) {
                    maxL = height[l];
                }
                total += maxL - height[l];
                l++;
            //deal with right side 
            } else {
                if (height[r] > maxR) {
                    maxR = height[r];
                }
                total += maxR - height[r];
                r--;
            }
        }

        return total;
    }
}
