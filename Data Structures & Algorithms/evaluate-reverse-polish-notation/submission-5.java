/*
    Stack: another approach not use shared instance int var is to convert to list
    and at each dive subtract token from that list 
*/

class Solution {

    private Set<String> set = new HashSet<>();

    public int evalRPN(String[] tokens) {
        // init set
        set.add("*");
        set.add("/");
        set.add("+");
        set.add("-");
        // caveat Arrays.asList returns fixed size list!
        List<String> list = new ArrayList<>(Arrays.asList(tokens));
        return recurse(list);
    }

    private int recurse(List<String> tokens) {
        // caveat 2 - remove modifyes the list! (which we need in this case)
        String token = tokens.remove(tokens.size() - 1);
        
        if (!set.contains(token)) {
            return Integer.parseInt(token);
        }

        int right = recurse(tokens);
        int left = recurse(tokens);

        return switch(token) {
            case "*" -> left * right;
            case "/" -> left / right;
            case "+" -> left + right;
            case "-" -> left - right;
            default -> throw new RuntimeException();
        };
    }
}
