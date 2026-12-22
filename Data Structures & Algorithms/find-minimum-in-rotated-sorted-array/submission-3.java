/*


             1 2  3  4 5  
             5 1  2  3 4    mid < r
             4 5  1  2 3.   mid < r
             3 4  5  1 2.   mid > r

            // smallest num can be either left side or right side of mid
             l > r && l > mid
             l > r && l < mid
             l < r, no rotation, then just return nums[0]

             [4,5,6,7,0,1,2] mid = 7

             time: O(logn), space: O(1)
*/             
class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length - 1;
        int min = Integer.MAX_VALUE;

        if (nums[l] < nums[r]) 
            return nums[0];

        while (l <= r) {
            int mid = l + (r - l) / 2;
            min = Math.min(min, nums[mid]);
            // search left side
            if (nums[r] > nums[mid]) {
                r = mid - 1;
            // search right side
            } else {
                l = mid + 1;
            }
   
        }
        return min;
    }
}
