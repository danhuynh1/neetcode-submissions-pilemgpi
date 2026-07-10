class Solution {
    public int maxArea(int[] heights) {
        int response = 0;
        int l = 0, r = heights.length - 1;

        int area = 0;
        while (l < r) {
            area = (r - l) * Math.min(heights[l], heights[r]);
            response = Math.max(response, area);
            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }
        return response;
    }
}
