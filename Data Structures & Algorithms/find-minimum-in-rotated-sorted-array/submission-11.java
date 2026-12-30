class Solution {
    public int findMin(int[] nums) {
        int start = 0, end = nums.length - 1;
        while (start < end ) {
            int median = start + (end - start) / 2;
            if (median == nums.length - 1) {
                return Math.min(nums[median], nums[median - 1]);
            }
            if (median == 0) {
                return Math.min(nums[median], nums[median + 1]);
            }
            if (nums[median - 1] > nums[median]) {
                return nums[median];
            }
            if (nums[median + 1] < nums[median]) {
                return nums[median + 1];
            }
            if (nums[median - 1] < nums[end]) end = median - 1;
            else start = median + 1;
        }
        return nums[start];
    }
}
