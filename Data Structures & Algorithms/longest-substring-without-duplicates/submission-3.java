class Solution {
    /* x y z y
       d v d f -> v d f
        once hit dup, discard all chars before this dup

        s="tmmzuxt"


        time:O(n), space: O(n)
    */
    public int lengthOfLongestSubstring(String s) {
        // edge case
        if (s.length() < 2) return s.length();
        int p = -1;  
        Map<Character, Integer> map = new HashMap<>();
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            if (map.containsKey(c)) {
                p = Math.max(map.get(c), p);
            }
            map.put(c, i);
            max = Math.max(max, i - p);
        }
        return max;
    }
}
