class Solution {
    public boolean isValid(String s) {
        final Deque<Character> openParentheses = new ArrayDeque<>();
        final Set<Character> CLOSED_PARENTHESES = Set.of(')', ']', '}');
        for (int i = 0; i < s.length(); i++) {
            if (!CLOSED_PARENTHESES.contains(s.charAt(i))) openParentheses.push(s.charAt(i));
            else {
                if (openParentheses.isEmpty()) return false;
                if (!isCompatible(openParentheses.pop(), s.charAt(i))) return false;
            }
        }
        return openParentheses.isEmpty();
    }

    public boolean isCompatible(Character open, Character closed) {
        return switch (closed) {
            case ')' -> open == '(';
            case ']' -> open == '[';
            case '}' -> open == '{';
            default -> throw new IllegalArgumentException("this character is not recognized : " + closed);
        };
    }
}
