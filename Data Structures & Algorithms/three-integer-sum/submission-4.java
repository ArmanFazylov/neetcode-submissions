class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> res = new HashSet<>();
        if (nums == null || nums.length < 3) return new ArrayList<>(res);
        Arrays.sort(nums); //nlogn

        for (int i = 0; i < nums.length - 2; i++) { 
            // edge case 2: if num[i] > 0, then all rest won't add up 0!
            if (nums[i] > 0) break;
            // edge case 3: skip dups for first numbers
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(List.of(nums[i], nums[l], nums[r]));
                    // caveat: need to still continue search
                    l++;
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
