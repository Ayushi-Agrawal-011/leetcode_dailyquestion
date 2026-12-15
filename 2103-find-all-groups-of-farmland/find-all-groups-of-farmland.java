class Solution {
  List<List<Integer>> ans=new ArrayList<>();

    public int[][] findFarmland(int[][] grid) {
    

     for(int i=0;i<grid.length;i++){
   
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==1 ){
                List<Integer> ll=new ArrayList<>();
                ll.add(i);
                ll.add(j);
                ll.add(i);
                ll.add(j);
                dfs(grid,i,j,ll);
                ans.add(ll);
            }
        }
     }
     int[][]res=new int[ans.size()][4];
     for(int i=0;i<ans.size();i++){
        res[i][0]=(int)ans.get(i).get(0);
         res[i][1]=(int)ans.get(i).get(1);
          res[i][2]=(int)ans.get(i).get(2);
           res[i][3]=(int)ans.get(i).get(3);
     }

     return res;       
    }
    public void dfs(int[][]grid,int i,int j,List<Integer> ll){
        if(i<0 || j<0 || i>=grid.length || j>=grid[0].length || grid[i][j]==0 ){
            return;
        }
 
         grid[i][j] = 0;
  ll.set(2, Math.max(ll.get(2), i));
ll.set(3, Math.max(ll.get(3), j));

    dfs(grid,i+1,j,ll);
dfs(grid,i-1,j,ll);
dfs(grid,i,j+1,ll);
dfs(grid,i,j-1,ll);

    }
}