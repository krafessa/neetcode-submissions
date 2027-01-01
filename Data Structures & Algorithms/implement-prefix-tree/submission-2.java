class PrefixTree {
    private final Set<String> prefixTree;
    private final Set<String> possiblePrefixes;

    public PrefixTree() {
         prefixTree = new HashSet<>();
         possiblePrefixes = new HashSet<>();
    }

    public void insert(String word) {
        prefixTree.add(word);
        for (int i = 1; i < word.length(); i++) {
            possiblePrefixes.add(word.substring(0, i));
        }
    }

    public boolean search(String word) {
        return prefixTree.contains(word);
    }

    public boolean startsWith(String prefix) {
        return search(prefix) || possiblePrefixes.contains(prefix);
    }
}
