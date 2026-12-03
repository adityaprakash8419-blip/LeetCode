
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign new groups to -1 items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Create graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 3: Build graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort of groups
        List<Integer> groupOrder =
            topoSort(groupGraph, groupIndegree);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort of items
        List<Integer> itemOrder =
            topoSort(itemGraph, itemIndegree);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 6: Group items according to their order
        List<List<Integer>> orderedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            orderedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            orderedItems.get(group[item]).add(item);
        }

        // Step 7: Build final answer
        List<Integer> result = new ArrayList<>();

        for (int g : groupOrder) {
            result.addAll(orderedItems.get(g));
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    List<Integer> topoSort(List<List<Integer>> graph,
                           int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();

            result.add(node);

            for (int next : graph.get(node)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}
