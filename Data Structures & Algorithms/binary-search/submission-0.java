// time: log(n), space: log(n)
class Solution {
    public int search(int[] nums, int target) {
        return search(0, nums.length - 1, target, nums);
    }

    private int search(int l, int r, int target, int[] nums) {
        if (l > r) return -1;
        int mid = l + (r - l) / 2;
        if (nums[mid] == target) return mid;
        if (target > nums[mid]) return search(mid + 1, r, target, nums);
        return search(l, mid - 1, target, nums);
    }
}
