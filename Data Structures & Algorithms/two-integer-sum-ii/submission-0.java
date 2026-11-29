class Solution {
    // [0,1,1,2,3,4] target: 3
    // sorted -> means can use BinarySearch!
    // time: N for outer loop, logn for binary => nlogn, space: O(1)
    public int[] twoSum(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            int rem = target - numbers[i];
            int complIdx = find(numbers, i + 1, rem);
            if (complIdx != -1)
                return new int[] {i + 1, complIdx + 1};
        }
        return new int[] {};
    }

    private int find(int[] numbers, int start, int v) {
        int l = start;
        int r = numbers.length - 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (numbers[mid] == v)
                return mid;
            if (numbers[mid] > v) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return -1;
    }
}
