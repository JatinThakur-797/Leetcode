class Solution {
   private boolean[] visited;
    private boolean[] safe;

    private boolean dfs(int i, int[][] graph) {
        if (visited[i]) {
            return safe[i];
        }

        visited[i] = true; // safe[i] starts false, so hitting i again in a cycle returns false

        for (int next : graph[i]) {
            if (!dfs(next, graph)) {
                return false;
            }
        }

        safe[i] = true;
        return true;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        visited = new boolean[n];
        safe = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, graph);
            }
        }

        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}