// repeat
class Solution {

    private record Pair(
        int temp,
        int idx
    ) {}

    public int[] dailyTemperatures(int[] temps) {
        if (temps == null || temps.length == 0) {
            return new int[]{};
        }
        int n = temps.length;
        int[] res = new int[n];

        Stack<Pair> waitingForWarmer = new Stack<>();

        for (int i = 0; i < n; i++) {
            while (!waitingForWarmer.isEmpty() && waitingForWarmer.peek().temp < temps[i]) {
                Pair p = waitingForWarmer.pop();
                res[p.idx] = i - p.idx;
            }
            waitingForWarmer.push(new Pair(temps[i], i));
        }

        return res;
    }
}
