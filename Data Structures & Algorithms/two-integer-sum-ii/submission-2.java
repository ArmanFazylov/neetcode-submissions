class Solution {
    /**
     * Finds the indices of two numbers in a sorted array that add up to a target.
     * 
     * Algorithm: Two-Pointer Technique
     * - Left pointer (l) starts at the beginning (smallest element).
     * - Right pointer (r) starts at the end (largest element).
     * - Since the array is sorted, we can safely adjust pointers based on the sum comparison.
     * 
     * Time Complexity: O(N) - Each element is visited at most once as pointers converge.
     * Space Complexity: O(1) - Constant auxiliary space.
     */
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;

        while (l < r) {
            // Find what number is needed to pair with the current right element
            int rem = target - numbers[r];

            // If the required remainder is smaller than the smallest available element (numbers[l]),
            // it means numbers[r] is too large. Decrement r to check a smaller value.
            if (rem < numbers[l]) {
                r--;
                continue;
            }

            // If the remainder matches numbers[l], we've found our target pair!
            // Note: problem requires 1-based indexing, hence + 1.
            if (rem == numbers[l]) {
                return new int[]{l + 1, r + 1};
            } 
            // Otherwise, the sum is too small, so increment l to increase numbers[l].
            else {
                l++;
            }
        }

        // Return empty array if no pair exists
        return new int[]{};
    }
}
