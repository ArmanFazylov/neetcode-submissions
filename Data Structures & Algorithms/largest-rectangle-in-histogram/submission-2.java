/*
    optimal solution using stack

    key concepts: 
    idea of using monoincreasing stack and popping once hit smaller bar
    idea of extending bars to right, as well to the left (last popped idx)
    idea of processing accumulated leftover stack by extending to right end (since there are no more smaller elements in the right)
    idea of using Pair to store index & height

    very good expl. https://www.youtube.com/watch?v=ZGMw8Bvpwd4

    time: O(n), space: O(n)

*/
class Solution {
    private record Pair(
        int idx, 
        int h
    ){}

    public int largestRectangleArea(int[] heights) {
        // edge case:
        if (heights == null || heights.length == 0) return 0;
        
        Stack<Pair> stack = new Stack<>();
        int maxArea = 0;
        for (int i = 0; i < heights.length; i++) {
            // track leftwall
            int left = i;
            // process mono stack - when hit smaller bar
            while (!stack.isEmpty() && heights[i] < stack.peek().h) {
                Pair p = stack.pop();
                int w = i - p.idx; // where i = right wall, idx = left wall
                int h = p.h;
                maxArea = Math.max(maxArea, w * h);
                left = p.idx; // to extend all the way to the leftside
            }
            stack.push(new Pair(left, heights[i]));
        }

        // process leftover stack items: at this point there are no smaller bars to the right, so can extend until n
        while (!stack.isEmpty()) {
            Pair p = stack.pop();
            int w = heights.length - p.idx;
            int h = p.h;
            maxArea = Math.max(maxArea, w * h);
        }

        return maxArea;
    }
}
