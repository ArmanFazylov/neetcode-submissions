/*
    using monotonic decreasing stack
    when height[i] > stack.top()
    then height is right wall
    height[pop] is bottom wall
    height[top] is left wall

    caveats:
    calculate horizontal water
    store indexes at stack

    time: O(n), space: O(n)

*/
class Solution {
    public int trap(int[] height) {
        // edge case
        if (height == null || height.length < 3) return 0;
        
        int res = 0;
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[i] >= height[stack.peek()]) {
                int r = i;
                int b = stack.pop();
                if (stack.isEmpty()) break; // caveat - might peek at NPE
                int l = stack.peek();
                int w = i - stack.peek() - 1; // caveat -- width bwt left & right wall
                int h = Math.min(height[r], height[l]) - height[b];

                res += h * w;
            }
            stack.push(i);
        }
        return res;
    }
}
