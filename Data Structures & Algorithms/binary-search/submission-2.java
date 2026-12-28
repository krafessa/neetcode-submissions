class Solution {
    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end ) {
            int medium = start +  (end - start ) / 2;
            if (nums[medium] == target) {
                return medium;
            } else if (nums[medium] > target) {
                end = medium-1;
            } else {
                start = medium+1;
            }
        }
        return -1;
    }
}
