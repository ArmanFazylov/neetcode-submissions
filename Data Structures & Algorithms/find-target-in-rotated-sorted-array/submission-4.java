class Solution {
    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) return -1;

        int l = 0;
        int r = nums.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) return mid;
            // abnormal sorted half [3,4,5,6,1,2]
                                //   6,1,2,3,4,5
            
            // if normal left side: nums[l] < nums[mid],    
                                                    //.  and target < mid, search left side
                                                          //    else        search right side
            // if normal right side: nums[mid] < nums[r],
                                                    //   and target > mid, search right side
                                                    //.  and target < mid, search left side
            if (nums[mid] >= nums[l]) {
                if (target < nums[mid] && target >= nums[l]) 
                    r = mid - 1;
                else
                    l = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[r]) {
                    l = mid + 1;
                } else
                    r = mid - 1;
            }
        }
        return -1;
    }
}
