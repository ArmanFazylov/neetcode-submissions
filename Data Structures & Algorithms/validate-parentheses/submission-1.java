/*
    solution using map & stack
    use map for each closing bracked store corresponding opening
    
    once hit closing bracked, pop from stack and compare opening brackes
    time: O(n), space: O(n)

*/

class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put(')','(');
        map.put(']','[');
        map.put('}', '{');

        Stack<Character> stack = new Stack<>();    
        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            if (!map.containsKey(c)) {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                if (map.get(c) != stack.pop()) return false;
            }
        }

        return stack.isEmpty();
    }
}
