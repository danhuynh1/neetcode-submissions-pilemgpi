class Solution {
    public int largestRectangleArea(int[] heights) {
        int maxArea = 0;
        Stack<int[]> stack = new Stack<>();

        for (int i = 0 ; i < heights.length; i ++){
            int start = i;
            //check if top of the stack is greater than the current height, 
            // if we can't go further forward, we pop to check the area that is possible
            // we go backwards while possible and calculate the area
            while (!stack.isEmpty() && stack.peek()[1] > heights[i]){
                int[] top = stack.pop();
                int index = top[0];
                int height = top[1];
                maxArea = Math.max(maxArea, height * (i - index));
                start = index;
            }
//push where index and height is still in incremental (area is possible)
            stack.push(new int[]{start,heights[i]});
        }
//check the remaining area as they can extend to the end of the histogram.
        for (int[] pair : stack){
            int index = pair[0];
            int height = pair[1];
            maxArea = Math.max(maxArea, height * (heights.length - index));
        }
        return maxArea;

    }
}
