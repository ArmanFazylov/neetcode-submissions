// sln from Neetcode
/*
    Intuition
Because the array is sorted, we can use two pointers to adjust the sum efficiently.
If the current sum is too big, moving the right pointer left makes the sum smaller.
If the sum is too small, moving the left pointer right makes the sum larger.
This lets us quickly close in on the target without checking every pair.

Algorithm
Initialize two pointers:
l = 0 (start)
r = len(numbers) - 1 (end)
While l < r:
Compute curSum = numbers[l] + numbers[r].
If curSum > target, move r left to reduce the sum.
If curSum < target, move l right to increase the sum.
If curSum == target, return [l + 1, r + 1].
If no pair matches the target, return an empty list.



*/

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;

        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum == target) 
                return new int[]{l + 1, r + 1};
            else if (sum > target) 
                r--;
            else 
                l++;
            
        }
        return new int[]{};
    }
}
