/*
    repeating to frozen in my mind
    solution using sorting + 2 pointers

    time: O(n^2), space: O(n)

*/
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        // edge case:
        if (nums == null || nums.length < 3) return new ArrayList<>();
        
        Set<List<Integer>> res = new HashSet<>();
        
        Arrays.sort(nums); // nlogn

        for (int i = 0; i < nums.length - 2; i++) {
            // edge case: first val should be negative, o/w won't add up to 0 
            if (nums[i] > 0) break;

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    List<Integer> pick = new ArrayList<>();
                    pick.add(nums[i]);
                    pick.add(nums[l]);
                    pick.add(nums[r]);
                    res.add(pick);
                    l++; // check the rest
                    r--;
                } else if (sum < 0) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return new ArrayList<>(res);
    }
}
