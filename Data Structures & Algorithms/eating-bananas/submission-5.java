class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxBananas = 1;
        for (final int num : piles) maxBananas = Math.max(maxBananas, num);
        int start = 1, end = maxBananas;
        while (start <= end) {
            int medianSpeed = start + (end - start) / 2;
            long timeNeeded = 0;
            for (int pile : piles) timeNeeded += pile / medianSpeed + ( pile % medianSpeed == 0 ? 0 : 1);
            if (timeNeeded > h) start = medianSpeed + 1;
            else end = medianSpeed - 1;
        }
        return start;
    }
}
