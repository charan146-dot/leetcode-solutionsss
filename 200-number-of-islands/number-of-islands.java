class Solution {
    public int numIslands(char[][] grid) {

  int m=grid.length;
  int n=grid[0].length;
  boolean vis[][] =new boolean[m][n];
  int count=0;
  for(int i=0;i<m;i++){
    for(int j=0;j<n;j++){
        if(grid[i][j]=='1' && !vis[i][j]){
            count++;
            Queue<int[]> q=new LinkedList<>();
            q.add(new int[]{i,j});
            vis[i][j]=true;
            while(!q.isEmpty()){
                int[] curr=q.poll();
                int r=curr[0];
                int c=curr[1];
                for(int x=-1;x<=1;x++){
                    for(int y=-1;y<=1;y++){
                   
                   if(Math.abs(x)+Math.abs(y)!=1)
                   continue;
                   int nr=r+x;
                   int nc=c+y;


                   if(nr>=0 && nr<m && nc>=0 && nc<n && grid[nr][nc]=='1' && !vis[nr][nc]){
                    q.add(new int[]{nr,nc});
                    vis[nr][nc]=true;

                   }
                    }
                }
            }

            
        }



    }
  }


   return count;
        
    }
}