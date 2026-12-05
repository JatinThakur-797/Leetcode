class Solution {
     private final int[][] dir = new int[][]{ {-1,0},  {0,-1},  {1,0},  {0,1}};
   
    public int orangesRotting(int[][] grid) {
        int time = 0;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        for(int i = 0 ; i<grid.length ; i++){
            for(int j = 0 ; j<grid[0].length; j++){
                if(grid[i][j] == 2) q.offer(new int[]{i,j});
                else if (grid[i][j] == 1) fresh++;
            }
        }
        if(fresh == 0) return 0;
       while(!q.isEmpty() && fresh > 0){
        int size = q.size();

        for(int i = 0 ; i<size ; i++){
            int r = q.peek()[0];
            int c = q.peek()[1];
            q.remove();
            for(int[] d : dir){
                int nr = r+d[0];
                int nc = c+d[1];

                if(nr < 0 || nc < 0 || nr >= grid.length || nc >= grid[0].length || grid[nr][nc] == 0 || grid[nr][nc] == 2) continue;

                grid[nr][nc] = 2;
                fresh--;
                q.offer(new int[]{nr,nc});
            } 

        }
        time++;
       } 
       return fresh != 0 ? -1 : time;
    }
}