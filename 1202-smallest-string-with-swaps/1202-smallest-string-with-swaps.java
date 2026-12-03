import java.util.*;

class Solution {

    private int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        int[] parent = new int[n];

        // Initially, every index is its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices that can be swapped
        for (List<Integer> pair : pairs) {
            int a = find(parent, pair.get(0));
            int b = find(parent, pair.get(1));

            if (a != b) {
                parent[a] = b;
            }
        }

        // Store characters of each connected component
        // using a Min Heap
        Map<Integer, PriorityQueue<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            groups.computeIfAbsent(root, x -> new PriorityQueue<>())
                  .offer(s.charAt(i));
        }

        // Build the lexicographically smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);
            result.append(groups.get(root).poll());
        }

        return result.toString();
    }
}