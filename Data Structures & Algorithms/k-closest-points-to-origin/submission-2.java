class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // max heap of size k because the kth closest points to the origin are the points whith the minimal distance 
        // to the origin, so if we need to add a new point we only have to compare it to the head of the pq
        final Comparator<int[]> compareDistances = (pointX, pointY) -> {
            double dX = Math.pow(pointX[0], 2) + Math.pow(pointX[1], 2);
            double dY = Math.pow(pointY[0], 2) + Math.pow(pointY[1], 2);
            return Double.compare(dX, dY);
        };
        final PriorityQueue<int[]> pq = new PriorityQueue<>(k, compareDistances.reversed()); 
        for (final int[] point : points) {
            if (pq.size() < k) pq.offer(point);
            else {
                if (compareDistances.compare(pq.peek(), point) == 1) {
                    pq.poll();
                    pq.offer(point);
                }
            }
        }
        final int[][] closest = new int[k][];
        int current = 0;
        while (!pq.isEmpty()) {
            closest[current] = pq.poll();
            current++;
        }
        return closest;
    }
}
