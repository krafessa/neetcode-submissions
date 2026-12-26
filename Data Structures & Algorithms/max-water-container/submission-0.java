class Solution {
    public int maxArea(int[] heights) {
        int start = 0, end = heights.length - 1;
        int maximum = 0;
        while (start < end) {
            int area = Math.min(heights[start], heights[end]) * (end - start);
            maximum = Math.max(area, maximum);
            if (heights[start] < heights[end]) {
                start++;
            } else if (heights[start] > heights[end]) {
                end--;
            } else {
                start++;
                end--;
            }
        }
        return maximum;
    }
}
