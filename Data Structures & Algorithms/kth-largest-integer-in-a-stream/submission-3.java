class KthLargest {

    private final PriorityQueue<Integer> pq;
    private final int size;

    public KthLargest(int k, int[] nums) {
        size = k;
        pq = new PriorityQueue<>(k, (a, b) -> Integer.compare(a, b));
        for (final int num : nums) add(num);
    }
    
    public int add(int val) {
        if (pq.size() < size) {
            pq.offer(val);
            return pq.peek();
        }
        if (pq.peek() <= val) {
            pq.poll();
            pq.offer(val);
        }
        return pq.peek();
    }
}
