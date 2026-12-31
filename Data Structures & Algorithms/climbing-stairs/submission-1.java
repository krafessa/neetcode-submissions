class Solution {
    public int climbStairs(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        int s_1 = 2;
        int s_2 = 1;
        int current = 3;
        int nbCurrent = s_1 + s_2;
        while (current < n) {
            s_2 = s_1;
            s_1 = nbCurrent;
            nbCurrent = s_2 + s_1;
            current++;
        }
        return nbCurrent;
    }
}
