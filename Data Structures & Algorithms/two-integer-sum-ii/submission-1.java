/*
    adding numL + numR > target, then, numR is too large since addding with smallest element  exceeds the target

    [1,1,2,3,4] 3

    

*/
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int r = numbers.length - 1;
        while (l < r) {
            int rem = target - numbers[r];
            if (rem < numbers[l]) {
                r--;
                continue;
            }
            if (rem == numbers[l])
                return new int[]{l + 1, r + 1};
            else
                l++;
        }
        return new int[]{};
    }
}
