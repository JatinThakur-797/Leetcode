class Solution { 
    private boolean[][] visited;    
    private final int[][] dir = new int[][]{ {-1,0},  {0,-1},  {1,0},  {0,1}};
    private void dfs(char[][] grid, int i , int j){
        if(visited[i][j]) return;
        visited[i][j] = true;
        int m = grid.length;
        int n = grid[0].length;
        for(int[] d : dir){
            int r = i + d[0];
            int c = j + d[1];
        
        if(r < 0 || c < 0 || r >= m || c >= n || grid[r][c] == '0')continue;
        dfs(grid, r, c);
            
        }
    }
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
       visited = new boolean[m][n];
        int ans = 0;
       for(int i = 0 ; i<m ; i++){
        for(int j = 0 ; j<n ; j++){
            if( grid[i][j] == '1' && !visited[i][j]){
                System.out.println(i + " " + j);
                ans++;
                dfs(grid, i, j);
            }
        }
       } 
       return ans;

    }
}