class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maximum = 0, start = 0, end = 0;
        final Set<Character> set = new HashSet<>();
        while (start <= end && end < s.length()) {
            while (end < s.length() && !set.contains(s.charAt(end))) {
                set.add(s.charAt(end));
                end++;
            }
            maximum = Math.max(maximum, set.size());
            if (end >= s.length()) return maximum;
            while (start < end && set.contains(s.charAt(end))) {
                set.remove(s.charAt(start));
                start++;
            }
        }
        return maximum;
    }
}
