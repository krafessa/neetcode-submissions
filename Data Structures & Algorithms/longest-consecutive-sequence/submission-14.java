class Solution {
    public int longestConsecutive(int[] nums) {
        int maximum = 0;
        final Set<Integer> set = new HashSet<>();
        for (final int num : nums) set.add(num);
        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num, length =0;
                while (set.contains(current)) {
                    length++;
                    current++;
                }
                maximum = Math.max(length, maximum);
            } 
        }
        return maximum;
    }
}
