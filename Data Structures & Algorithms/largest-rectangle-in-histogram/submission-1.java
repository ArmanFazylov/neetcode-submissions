/*
    optimal solution using stack 
    time: O(n), space: O(n)
*/
class Solution {
    private record Pair(
        int idx,
        int h
    ){}

    public int largestRectangleArea(int[] heights) {
        // e.c.: 
        if (heights == null || heights.length == 0) return 0;

        int n = heights.length;
        Stack<Pair> stack = new Stack<>(); //waiting bars
        int maxArea = 0;

        for (int i = 0; i < n; i++) {
            int leftMost = i;
            while (!stack.isEmpty() && heights[i] < stack.peek().h) {
                Pair p = stack.pop();
                int area = p.h * (i - p.idx);
                maxArea = Math.max(maxArea, area);
                leftMost = p.idx;
            }
            // key caveat
            stack.push(new Pair(leftMost, heights[i]));
        }

        // here is monotonic stack
        // remaining elements have no smaller bar to their right,
        // meaning their rectangles can extend all the way to the right end of the histogram
        while (!stack.isEmpty()) {
            Pair p = stack.pop();
            int area = 0;
            area = p.h * (n - p.idx); // caveat 2!!
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
