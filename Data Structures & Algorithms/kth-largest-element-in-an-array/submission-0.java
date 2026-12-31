class Solution {
    public int findKthLargest(int[] nums, int k) {
        final PriorityQueue<Integer> pq = new PriorityQueue<>(k, (a, b) -> Integer.compare(a, b));
        for (final int num : nums) {
            if (pq.size() < k) pq.offer(num);
            else {
                if (pq.peek() <= num) {
                    pq.poll();
                    pq.offer(num);
                }
            }
        }
        return pq.peek();
    }
}
