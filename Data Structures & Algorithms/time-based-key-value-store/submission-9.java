class TimeMap {
    
    private final Map<String, List<Integer>> firstMap;
    private final Map<Integer, String> secondMap;

    public TimeMap() {
        firstMap = new HashMap<>();
        secondMap = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
       firstMap.computeIfAbsent(key, k -> new ArrayList<>()).add(timestamp);
       secondMap.put(timestamp, value);
    }
    
    public String get(String key, int timestamp) {
        final List<Integer> list = firstMap.getOrDefault(key, new ArrayList<>());
        int found = find(list.toArray(new Integer[0]), timestamp);
        return found == -1 ?  "" : secondMap.get(found);
    }

    public int find(Integer[] nums, int target) {
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int median = start + (end - start) / 2;
            if (nums[median] == target) return target;
            else if (nums[median] > target) end = median - 1;
            else start = median + 1;
        } 
        return end >= 0 && nums[end] <= target ? nums[end] : -1;
    }
}
