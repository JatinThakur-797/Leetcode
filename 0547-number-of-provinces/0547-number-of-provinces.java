class Solution {
      private boolean[] vis;

    public void dfs(int[][] arr, int i) {
        vis[i] = true; // Mark the current city as visited upon entry
        
        for (int j = 0; j < arr.length; j++) {
            // Check 0-based index j consistently
            if (arr[i][j] == 1 && !vis[j]) {
                dfs(arr, j);
            }
        }
    }

    public int findCircleNum(int[][] arr) {
        int n = arr.length;
        vis = new boolean[n]; // Size n instead of n + 1
        int val = 0;
        
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                val++;
                dfs(arr, i);
            }
        }
        return val;
    }}