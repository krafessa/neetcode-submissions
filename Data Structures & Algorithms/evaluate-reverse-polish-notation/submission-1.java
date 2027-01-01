class Solution {
    public int evalRPN(String[] tokens) {
        final Set<String> allowedOperands = Set.of("+", "-", "*", "/");
        final Deque<Integer> operators = new ArrayDeque<>();
        for (final String token : tokens) {
            if (!allowedOperands.contains(token)) operators.push(Integer.valueOf(token));
            else {
                int operatorB = operators.pop();
                int operatorA = operators.pop();
                operators.push(evaluate(operatorA, operatorB, token));
            }
        }        
        return operators.pop();
    }

    public int evaluate(Integer operatorA, Integer operatorB, String operand) {
        return switch (operand) {
            case "+" -> operatorA + operatorB;
            case "*" -> operatorA * operatorB;
            case "-" -> operatorA - operatorB;
            case "/" -> operatorA / operatorB;
            default -> -1;
        };
    }
}
