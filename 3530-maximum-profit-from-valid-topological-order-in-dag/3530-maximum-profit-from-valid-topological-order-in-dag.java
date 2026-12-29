class Solution {
   

    public int maxProfit(int V, int[][] edges, int[] score) {
        int[] prereq = new int[V];
        for (int[] e : edges) {
            prereq[e[1]] |= (1 << e[0]);
        }

        int totalMasks = 1 << V;
        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {
            if (dp[mask] == -1) continue; // unreachable subset

            int pos = Integer.bitCount(mask) + 1; // 1-based position
            for (int u = 0; u < V; u++) {
                boolean notDone = (mask & (1 << u)) == 0;
                boolean unlocked = (mask & prereq[u]) == prereq[u];

                if (notDone && unlocked) {
                    int nextMask = mask | (1 << u);
                    dp[nextMask] = Math.max(dp[nextMask], dp[mask] + pos * score[u]);
                }
            }
        }

        return dp[totalMasks - 1];
    }
}