class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;
        int t = 0;
       for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 1){
                    fresh++;
                }
                else if(grid[i][j] == 2){
                    q.offer(new int[]{i,j});
                }
            }
       } 
       if(fresh == 0){
        return 0;
       }
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
       while(!q.isEmpty() && fresh>0){
            int size = q.size();

            for(int k=0;k<size;k++){
                int[] curr = q.poll();
                int r = curr[0];
                int c = curr[1];

                for(int d = 0; d < 4; d++){
                int nr = r + dr[d];
                int nc = c + dc[d];

                if(nr>=0 && nr<grid.length && nc>=0 && nc< grid[0].length && grid[nr][nc] == 1 ){
                    grid[nr][nc] = 2;
                    fresh--;
                    q.offer(new int[]{nr, nc});
                }
                }

            }
            t++;
            
        }

        return fresh==0 ? t : -1;
    }
}