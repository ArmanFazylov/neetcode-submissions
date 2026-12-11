// time: O(n), space: O(n)
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack = new Stack<>();
        Set<String> set = new HashSet<>();
        set.add("*");
        set.add("/");
        set.add("-");
        set.add("+");

        for (int i = 0; i < tokens.length; i++) {
            String c = tokens[i];
            if (!set.contains(c)) {
                stack.push(Integer.parseInt(c));
            } else {
                if (!stack.isEmpty()) {
                    int b = stack.pop();
                    int a = stack.pop();
                    if (c.equals("*")) 
                        stack.push(a * b);
                    else if (c.equals("/")) {
                        if (b != 0)
                            stack.push(a / b);
                    }    
                    else if (c.equals("+"))
                        stack.push(a + b);
                    else if (c.equals("-"))
                        stack.push(a - b);
                    else throw new RuntimeException("unknown operation!");

                }
            }
        }
        return stack.pop();
    }
}
