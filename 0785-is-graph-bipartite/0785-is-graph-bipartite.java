class Solution {
   
    public boolean isBipartite(int[][] graph) {
         int n = graph.length;
        int[] colors = new int[n]; 

     for (int start = 0; start < n; start++) {
            if (colors[start] != 0) continue; 

            Queue<Integer> q = new LinkedList<>();
            q.offer(start);
            colors[start] = 1;

            while (!q.isEmpty()) {
                int curr = q.poll();

                for (int neighbor : graph[curr]) {
                    if (colors[neighbor] == 0) {
                        colors[neighbor] = -colors[curr]; // Assign opposite color
                        q.offer(neighbor);
                    } else if (colors[neighbor] == colors[curr]) {
                        return false; // Same color conflict found
                    }
                }
            }
        }

        return true;

    }
}