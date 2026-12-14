// repeat
class Solution {

    Set<String> set = new HashSet<>();

    public int evalRPN(String[] tokens) {
        if (tokens == null || tokens.length == 0)
            return 0;

        set.clear();
        set.add("*");
        set.add("/");
        set.add("-");
        set.add("+");

        List<String> list = new ArrayList<>(Arrays.asList(tokens));

        return recurse(list);
    }

    private int recurse(List<String> tokens) {
        String token = tokens.remove(tokens.size() - 1);
        // if number, return it
        if (!set.contains(token)) {
            return Integer.parseInt(token);
        }

        // if operand, dive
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
