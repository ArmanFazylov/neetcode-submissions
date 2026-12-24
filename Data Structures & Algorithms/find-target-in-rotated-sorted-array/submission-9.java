class Solution {
    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;
        int l = 0;
        int r = nums.length - 1;

        // key idea:
        // 1) to find if left half is sorted
        // compare l & mid
        // 2) check if target on left, then check target on right side
        // 3) compare target >= <= on bounds (l, r)
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) return mid;
            // left sorted
            if (nums[l] <= nums[mid]) {
                // if target btw l & mid
                if (nums[l] <= target && target < nums[mid])
                    r = mid - 1;
                else 
                    l = mid + 1;
            // right sorted
            } else {
                // if target btw mid & r
                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                } else 
                    r = mid - 1;
            }
        }
        return -1;
    }
}
