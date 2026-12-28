class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s2.length() < s1.length()) {
            return false;
        }
        int[] occurrences = new int[26];
        for (int i =0; i < s1.length(); i++) occurrences[Character.toLowerCase(s1.charAt(i)) -  'a']++;
        int[] current = new int[26];
        for (int j = 0; j <= s1.length() - 1; j++) current[Character.toLowerCase(s2.charAt(j)) - 'a']++;
        if (Arrays.equals(occurrences, current)) return true;
        int start = 1, end = s1.length();
        while (start < end && end < s2.length()) {
            current[Character.toLowerCase(s2.charAt(start - 1)) - 'a']--;
            current[Character.toLowerCase(s2.charAt(end)) - 'a']++;
            if (Arrays.equals(occurrences, current)) return true;
            start++;
            end++;

        }
        return false;
    }
}
