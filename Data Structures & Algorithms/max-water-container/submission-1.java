class Solution {
    public int maxArea(int[] heights) {
        int start = 0, end = heights.length - 1;
        int maximum = 0;
        while (start < end) {
            maximum = Math.max(Math.min(heights[start], heights[end]) * (end - start), maximum);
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
