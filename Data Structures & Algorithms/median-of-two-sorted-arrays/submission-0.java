/*
    brute force solution, first build combined array, then find median
    time: O(n+m), space:O(n+m)
*/
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int p1 = 0;
        int p2 = 0;
        int[] nums = new int[nums1.length + nums2.length];
        int p = 0;
        while (p1 < nums1.length && p2 < nums2.length) {
            if (nums1[p1] < nums2[p2]) {
                nums[p++] = nums1[p1++];
            } else 
                nums[p++] = nums2[p2++];
        }

        while (p1 < nums1.length) {
            nums[p++] = nums1[p1++];
        }

        while (p2 < nums2.length) {
            nums[p++] = nums2[p2++];
        }

        int total = nums1.length + nums2.length;
        int mid = total / 2;
        if (total % 2 == 1) {
            return nums[mid];
        }
        return ((long) nums[mid - 1] + nums[mid]) / 2.0;
    }
}
