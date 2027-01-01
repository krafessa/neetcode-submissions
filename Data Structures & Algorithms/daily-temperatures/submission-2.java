class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int numberOfDays = temperatures.length;
        final int[] result = new int[numberOfDays];
        result[numberOfDays - 1] = 0;
        result[numberOfDays - 2] = temperatures[numberOfDays - 2] < temperatures[numberOfDays - 1 ] ? 1 : 0;
        int maximum = Math.max(temperatures[numberOfDays - 1], temperatures[numberOfDays - 2]);
        for (int i = temperatures.length - 2; i >= 0; i--) {
            if (temperatures[i] < temperatures[i+1] ) result[i] = 1;
            else {
                if (temperatures[i] >= maximum) maximum = temperatures[i];
                else {
                    for (int j = i + 1; j <= numberOfDays - 1; j++) {
                        if (temperatures[j] > temperatures[i]) {
                            result[i] = j - i;
                            break;
                        }
                    }
                }
            }
        }
        return result;
    }
}
