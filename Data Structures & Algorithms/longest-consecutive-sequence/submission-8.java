class Solution {
    public int longestConsecutive(int[] nums) {
        int maximum = 0;
        final Set<Integer> set = new HashSet<>();
        for (final int num : nums) set.add(num);
        for (final int num : nums) {
            if (!set.contains(num - 1)) {
                int current = num;
                int length = 0;
                while (set.contains(current)) {
                    set.remove(current);
                    length++;
                    current++;
                }
                maximum = Math.max(length, maximum);
            } 
        }
        return maximum;
    }
}
