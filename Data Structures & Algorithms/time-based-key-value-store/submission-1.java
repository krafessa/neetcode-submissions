class TimeMap {
    
    private final Map<String, Map<Integer, String>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
       map.computeIfAbsent(key, k -> new HashMap<>()).put(timestamp, value); 
    }
    
    public String get(String key, int timestamp) {
        final Map<Integer, String> map1 = map.getOrDefault(key, new HashMap<>());
        if (map1.isEmpty()) return "";
        int found = find(map1.keySet(), timestamp);
        if (found == -1) return "";
        return map1.get(found);
    }

    public int find(Set<Integer> nums, int target) {
        int current = target;
        while (!nums.contains(current) && current >= 0) current--;
        if (nums.contains(current)) return current;
        return -1;
    }
}
