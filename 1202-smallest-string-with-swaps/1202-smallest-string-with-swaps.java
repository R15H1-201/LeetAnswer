class Solution {
    private int[] parent;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        List<Character>[] componentCharacters = new List[n];
      
        for (int i = 0; i < n; ++i) {
            parent[i] = i;
            componentCharacters[i] = new ArrayList<>();
        }
      
        for (List<Integer> pair : pairs) {
            int indexA = pair.get(0);
            int indexB = pair.get(1);
            parent[find(indexA)] = find(indexB);
        }
      
        char[] charArray = s.toCharArray();
      
        for (int i = 0; i < n; ++i) {
            int root = find(i);
            componentCharacters[root].add(charArray[i]);
        }
      
        for (List<Character> component : componentCharacters) {
            component.sort((a, b) -> b - a);
        }
      
        for (int i = 0; i < n; ++i) {
            int root = find(i);
            List<Character> component = componentCharacters[root];
            charArray[i] = component.remove(component.size() - 1);
        }
      
        return String.valueOf(charArray);
    }
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}