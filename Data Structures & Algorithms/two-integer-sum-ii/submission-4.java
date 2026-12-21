class Solution {

    public int[] twoSum(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;

        while (l < r) {
            int rem = target - nums[l];
            if (rem > nums[r]) {
                l++;
            } else if (nums[r] == rem) {
                return new int[]{l + 1, r + 1};
            } else if (rem < nums[r]) {
                r--;
            }
        }
        return new int[]{};    
    }

    
}
