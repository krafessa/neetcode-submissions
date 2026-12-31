class Solution {
    public int lastStoneWeight(int[] stones) {
        final PriorityQueue<Integer> pq = new PriorityQueue<>(stones.length, (a, b) -> Integer.compare(b, a));
        for (final int stone : stones) pq.offer(stone);
        while (pq.size() >= 2) {
            int stoneY = pq.poll();
            int stoneX = pq.poll();
            if (stoneX != stoneY) pq.offer(stoneY - stoneX);
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }
}
