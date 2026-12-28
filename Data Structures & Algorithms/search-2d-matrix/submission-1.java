class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            int last = matrix[i][matrix[i].length - 1];
            if (last == target) {
                return true;
            } else if (last > target) {
                return search(matrix[i], target) != -1;
            } else {
                continue;
            }
        }
        return false;
    }

    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end ) {
            int medium = start + (end - start) / 2;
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
