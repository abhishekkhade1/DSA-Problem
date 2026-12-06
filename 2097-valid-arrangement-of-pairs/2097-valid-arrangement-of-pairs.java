class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    Map<Integer, Integer> degree = new HashMap<>();

    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        // 1. Build directed graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // 2. Find starting vertex
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // 3. Find Eulerian path
        dfs(start);

        // 4. Reverse path
        Collections.reverse(path);

        // 5. Convert vertices into edges
        int[][] result = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    private void dfs(int node) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.poll();

            dfs(next);
        }

        path.add(node);
    }
}