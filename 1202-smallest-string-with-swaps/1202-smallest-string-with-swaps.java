
class Solution {

    int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(i);
        }

        char[] result = s.toCharArray();

        for (List<Integer> indices : map.values()) {

            List<Character> chars = new ArrayList<>();

            for (int index : indices) {
                chars.add(s.charAt(index));
            }

            Collections.sort(chars);

            Collections.sort(indices);

            for (int i = 0; i < indices.size(); i++) {
                result[indices.get(i)] = chars.get(i);
            }
        }

        return new String(result);
    }

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }
}
