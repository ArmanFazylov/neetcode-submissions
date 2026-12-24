class Solution {
    public int search(int[] nums, int target) {
         if (nums == null || nums.length == 0) return -1;
         int l = 0;
         int r = nums.length - 1;
         while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) return mid;
            // if left is sorted
            if (nums[l] <= nums[mid]) {
                // if target btw l & mid
                if (target >= nums[l] && target < nums[mid]) {
                    r = mid - 1;
                } else  
                    l = mid + 1;
            // right is sorted
            } else {
                // if target btw mid & r
                if (nums[mid] < target && target <= nums[r])
                    l = mid + 1;
                else
                    r = mid - 1;
            }
         }
         return -1;
    }
}
