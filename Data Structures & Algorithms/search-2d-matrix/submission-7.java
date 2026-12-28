class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        final int[] endings = new int[matrix.length];
        for (int i = 0; i < matrix.length; i++) endings[i] = matrix[i][matrix[i].length - 1];
        int start = 0, end = endings.length - 1;
        while (start <= end) {
            int median = start + (end - start) / 2;
            if (endings[median] == target) {
                return true;
            } else if (endings[median] > target) {
                end = median - 1;
            } else {
                start = median + 1;
            }
        }
        if (start <= endings.length - 1) {
            return search(matrix[start], target) != -1;
        }
        return search(matrix[start - 1], target) != -1;
        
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
