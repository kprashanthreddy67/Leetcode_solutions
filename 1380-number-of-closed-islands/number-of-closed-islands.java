class Solution {
    public boolean check(int i,int j,int grid[][]){
        if(i>=grid.length || j>=grid[0].length || i<0 || j<0){
            return false;
        }
        if(grid[i][j]==1){
            return true;
        }
        grid[i][j]=1;
        boolean left=check(i,j-1,grid);
        boolean right=check(i,j+1,grid);
        boolean up=check(i-1,j,grid);
        boolean down=check(i+1,j,grid);
        return left && down && right && up;
    }
    public int closedIsland(int[][] grid) {
        int cnt=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0){
                    if(check(i,j,grid)==true){
                        cnt++;
                    }
                    // check(i,j,grid);
                }
            }
        }
        return cnt;
    }
}