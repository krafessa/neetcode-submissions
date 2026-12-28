class Solution {
    public int maxProfit(int[] prices) {
        int maximumProfit = 0;
        int buy = 0, sell = 1;
        while (sell > buy && sell < prices.length) {
            if (prices[sell] < prices[buy]) {
                buy = sell;
                sell++;
            } else {
                maximumProfit = Math.max(maximumProfit, prices[sell] - prices[buy]);
                sell++;
            }
        }
        return maximumProfit;
    }
}
