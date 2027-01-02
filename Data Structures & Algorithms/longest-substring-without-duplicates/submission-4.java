class Solution {
    public int lengthOfLongestSubstring(String s) {
        // edge case
        if (s.length() < 2) return s.length();

        Set<Character> set = new HashSet<>();
        int p = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            while (set.contains(c)) {
                set.remove(s.charAt(p));
                p++;
            }
            set.add(c);
            max = Math.max(max, i - p + 1);
        }
        return max;
    }
}
