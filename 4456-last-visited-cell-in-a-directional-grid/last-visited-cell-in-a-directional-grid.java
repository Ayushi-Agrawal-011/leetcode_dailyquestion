class Solution {
    public int[] lastVisitedCell(char[][] grid) {
        boolean [][]visited =new boolean[grid.length][grid[0].length];
        int i=0,j=0;
        int li=0,lj=0;
        while(i>=0 && j>=0 && i<grid.length && j<grid[0].length && !visited[i][j]){
            visited[i][j]=true;
            li=i;
            lj=j;
            if(grid[i][j]=='L')
            j--;
            else if(grid[i][j]=='R')
            j++;
           else  if(grid[i][j]=='U')
            i--;
              else  if(grid[i][j]=='D')
            i++;
        }
        return new int[]{li,lj};
    }
}