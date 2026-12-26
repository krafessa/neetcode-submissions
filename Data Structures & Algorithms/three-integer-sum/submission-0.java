class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        final Set<List<Integer>> result = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            List<List<Integer>> current = twoSum(sortedNums, i + 1, -sortedNums[i]);
            for (List<Integer> pair : current) {
                pair.add(sortedNums[i]);
                Collections.sort(pair);
                result.add(pair);
            }
        }
        return result.stream().toList();
    }

    
    public List<List<Integer>> twoSum(int[] nums, int from, int target) {
        final List<List<Integer>> list = new ArrayList<>();
        int start = from, end = nums.length - 1;
        while (start < end) {
            if (nums[start] + nums[end] == target) {
                List<Integer> pair = new ArrayList<>();
                pair.add(nums[start]);
                pair.add(nums[end]);
                list.add(pair);
                start++;
                end--;
            }
            else if (nums[start] + nums[end] > target) end--;
            else start++;
        }
        return list;
    }
}
