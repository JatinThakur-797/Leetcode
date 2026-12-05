class Solution {
     private final int[][] dir = new int[][]{ {-1,0},  {0,-1},  {1,0},  {0,1}};
    public int[][] floodFill(int[][] grid, int sr, int sc, int color) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr,sc});
        int val = grid[sr][sc];
        grid[sr][sc] = color;
        while(!q.isEmpty()){

            int r = q.peek()[0];
            int c = q.peek()[1];
            q.remove();
            for(int[] d : dir){
                int nR = r + d[0];
                int nC = c + d[1];

                if(nR < 0 || nC < 0 || nR >= grid.length || nC >= grid[0].length || grid[nR][nC] == color || grid[nR][nC] != val) continue;
                
                q.offer(new int[]{nR,nC});
                grid[nR][nC] = color;
            }
        }
        return grid;
    }
}