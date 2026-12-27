class Solution {
    public int check(int i,int j,int grid[][]){
        if(i>=grid.length || j>=grid[0].length || i<0 ||j<0){
            return 0;
        }
        if(grid[i][j]==0){
            return 0;
        }
        grid[i][j]=0;
        int left=check(i,j+1,grid);
        int right=check(i,j-1,grid);
        int down=check(i+1,j,grid);
        int up=check(i-1,j,grid);
        return 1+left+right+down+up; 
    }
    public int maxAreaOfIsland(int[][] grid) {
        int max=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    int area=check(i,j,grid);
                    max=Math.max(max,area);
                }
            }
        }
        return max;
    }
}