class MinStack {

    private final PriorityQueue<Integer> minPq;
    private final Deque<Integer> stack;

    public MinStack() {
        minPq = new PriorityQueue<>((a, b) -> Integer.compare(a, b));
        stack = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.offer(val);
        minPq.offer(val);
    }
    
    public void pop() {
        int poped = stack.pollLast();
        minPq.remove(poped);
    }
    
    public int top() {
        return stack.peekLast();
    }
    
    public int getMin() {
        return minPq.peek();
    }
}
