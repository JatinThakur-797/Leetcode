class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        boolean[][] vis = new boolean[m][n];
        List<int[]> ans = new ArrayList<>();
        for(int i = 0; i<m ; i++){
            for(int j = 0; j<n ; j++){

                if(vis[i][j] || land[i][j] == 0) continue;

                int sRow = i;
                int sCol = j;

                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[]{sRow, sCol});
                vis[sRow][sCol] = true;
                int eR = -1, eC = -1;
                while(!q.isEmpty()){
               int  r = q.peek()[0], c = q.peek()[1];
                 if(r > eR) eR = r;
                 if(c > eC) eC = c;
                    q.remove();
                    // right
                    if(c+1 < n && land[r][c+1] == 1 && !vis[r][c+1]){
                     q.offer(new int[]{r, c+1});
                    vis[r][c+1] = true;    
                    }
                    if(r+1 < m && land[r+1][c] == 1 &&  !vis[r+1][c]){
                        q.offer(new int[]{r+1, c});
                        vis[r+1][c] = true;
                    }
                }

                int[] arr = new int[]{sRow, sCol, eR, eC};
                ans.add(arr);
            }
        }
        
    int[][] a = new int[ans.size()][4];
    for(int i = 0; i<ans.size() ; i++){
        a[i] = ans.get(i);
    }
    return a;
    }
}