class Solution {
    public int trap(int[] height) {
        // edge case
        if (height == null  || height.length < 3) return 0;

        Stack<Integer> stack = new Stack<>();
        int res = 0;

        for (int r = 0; r < height.length; r++) {
            while (!stack.isEmpty() && height[r] >= height[stack.peek()]) {
                int b = stack.pop();
                if (stack.isEmpty())
                    break;
                int l = stack.peek();

                int w = r - l - 1;
                int h = Math.min(height[r], height[l]) - height[b];

                res += h * w;
            }
            stack.push(r);
        }

        return res;
    }
}
