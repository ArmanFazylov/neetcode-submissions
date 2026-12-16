// optimal solution using Monotonic stack
// main idea: is to use MonoStack to track temps that are waiting to find next larger temp
class Solution {
    // caveat: use pairs to track 2 data pieces
    private record Pair(
        int temp,
        int idx
    ){}

    public int[] dailyTemperatures(int[] temps) {
        Stack<Pair> stack = new Stack<>();
        int[] res = new int[temps.length];

        for (int i = 0; i < temps.length; i++) {
            int t = temps[i];
            while (!stack.isEmpty() && stack.peek().temp < t) {
                Pair p = stack.pop();
                res[p.idx] = i - p.idx;
            }
            stack.push(new Pair(t,i));
        }

        return res;
    }
}
