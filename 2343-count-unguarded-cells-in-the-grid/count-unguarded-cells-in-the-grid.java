class Solution {
    boolean[][]visited;
    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][]grid=new int[m][n];
        visited=new boolean[m][n];
        for(int i=0;i<guards.length;i++){
            grid[guards[i][0]][guards[i][1]]=1;
        }
        for(int i=0;i<walls.length;i++){
            grid[walls[i][0]][walls[i][1]]=-1;
        }
  for(int i=0;i<grid.length;i++){
    for(int j=0;j<grid[0].length;j++){
        if(grid[i][j]==1){
            dfs(grid,i,j);
        }
    }}
    int c=0;
     for(int i=0;i<grid.length;i++){
    for(int j=0;j<grid[0].length;j++){
        if(grid[i][j]==0){
          c++;
        }
    }}
    return c;
  
    }
  public void dfs(int[][]grid,int i,int j){

    // UP
    int r=i-1,c=j;
    while(r>=0 && grid[r][c]!=-1 && grid[r][c]!=1){
        grid[r][c]=-2;
        r--;
    }

    // DOWN
    r=i+1;
    while(r<grid.length && grid[r][c]!=-1 && grid[r][c]!=1){
        grid[r][c]=-2;
        r++;
    }

    // LEFT
    r=i;
    c=j-1;
    while(c>=0 && grid[r][c]!=-1 && grid[r][c]!=1){
        grid[r][c]=-2;
        c--;
    }

    // RIGHT
    c=j+1;
    while(c<grid[0].length && grid[r][c]!=-1 && grid[r][c]!=1){
        grid[r][c]=-2;
        c++;
    }
}
}