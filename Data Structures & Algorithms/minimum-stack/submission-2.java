class MinStack {

    private final Deque<Integer> stack;
    private final Deque<Integer> minStack;

    public MinStack() {
        stack = new ArrayDeque<>();
        minStack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty()) minStack.push(val);
        else if (minStack.peek() >= val) minStack.push(val);
    }
    
    public void pop() {
        if (stack.isEmpty()) return;
        if (!minStack.isEmpty() && Integer.compare(minStack.peek(), stack.pop()) == 0) {
            minStack.pop();
        }
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minStack.peek();
    }
}
