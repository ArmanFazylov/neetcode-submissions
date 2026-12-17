/* training on dp solution

1. Brute force is O(n²) because I repeatedly search for the next warmer day.
2. What if I already knew the answer for the day I am comparing against?
3. If that day is colder than my current day, I can safely skip everything until its next warmer
day.
4. To have those answers available, I need to iterate backwards.
5. I can reuse the output array as my DP storage.

*/

class Solution {
    public int[] dailyTemperatures(int[] temps) {
        if (temps == null || temps.length == 0)
            return new int[] {};
        int n = temps.length;
        int[] dp = new int[n];
        // work backwards, assuming we know prev
        for (int i = n - 2; i >= 0; i--) {
            int j = i + 1;
            // jump forwards processing "solved" ones
            // if current temp is warmer then prev solved one
            while (j < n && temps[i] >= temps[j]) {
                // edge case: if there are no warmer days for already solved
                if (dp[j] == 0) {
                    j = n;
                    break;
                }
                // jump j forward
                j = j + dp[j];
            }
            if (j < n) {
                 dp[i] = j - i; // either j is at the end, or temp[i] is colder then prev
            }
        }
        return dp;
    }
}
