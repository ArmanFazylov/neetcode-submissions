/* caveat for cases such as right operand is itself expression: 3 * (4 + 5) = 345+*

full: 345+*
left: 3, right: (4 + 5), oper: *
then  right side will be 45+, left 3
goes step down: right 5, left 4, add, go back up
*/
class Solution {

    private Set<String> set = new HashSet<>();
    private int idx; // caveat - use shared instance var to track state of dive

    public int evalRPN(String[] tokens) {
        set.add("*");
        set.add("/");
        set.add("+");
        set.add("-");
        idx = tokens.length;
        return recurse(tokens);
    }

    //  ["4", "13", "5", "/", "+"]
    private int recurse(String[] tokens) {
        
        String token = tokens[--idx];
        
        // if number return it
        if (!set.contains(token)) {
            return Integer.parseInt(token);
        }

        // if operand, dive deep (start with right)
        int right = recurse(tokens);
        int left = recurse(tokens);

        // now calculate res at operands
        switch(token) {
            case "*": return left * right;
            case "/": return left / right;
            case "+": return left + right;
            case "-": return left - right;
            default: throw new RuntimeException();
        }
    }
}
