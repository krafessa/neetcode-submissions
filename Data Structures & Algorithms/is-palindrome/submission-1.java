class Solution {
    public boolean isPalindrome(String s) {
    final String sL = s.toLowerCase();
    int start = 0, end = s.length() - 1;
    final Predicate<Character> isAlphaNumeric = c -> Character.isAlphabetic(c) || Character.isDigit(c);
    while (start <= end) {
        if (isAlphaNumeric.negate().test(sL.charAt(start))) {
            start++;
            continue;
        }
        if (isAlphaNumeric.negate().test(sL.charAt(end))) {
            end--;
            continue;
        }
        if (sL.charAt(start) != sL.charAt(end)) {
            return false;
        }
        start++;
        end--;
    }
    return true;
    }
}
