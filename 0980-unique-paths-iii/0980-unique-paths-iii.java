class Solution {
    int nonObstacle=0;
    int result=0;
    public int uniquePathsIII(int[][] grid) {
        int startingPointX=-1;
        int startingPointY=-1;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0 || grid[i][j]==1){
                    nonObstacle++;
                }
                if(grid[i][j]==1){
                    startingPointX=i;
                    startingPointY=j;
                }
            }
        }
        backTrack(grid,0,startingPointX,startingPointY);
        return result;

    }
    private void backTrack(int[][]grid,int count,int i,int j){
        // Base Case
        if(i>=grid.length || i<0 || j>=grid[0].length || j<0 || grid[i][j]==-1){
            return;
        }
        if(grid[i][j]==2){
            if(count==nonObstacle){
                result++;
            }
            return;
        }
        int temp=grid[i][j];
        grid[i][j]=-1;
        backTrack(grid,count+1,i,j+1) ;//  right
        backTrack(grid,count+1,i+1,j); //  down
        backTrack(grid,count+1,i,j-1) ;//  left
        backTrack(grid,count+1,i-1,j); //  up
        grid[i][j]=temp;
    } 
}