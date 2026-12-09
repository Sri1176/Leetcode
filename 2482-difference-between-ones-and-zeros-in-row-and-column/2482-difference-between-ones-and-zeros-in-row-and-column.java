class Solution {
    public int[][] onesMinusZeros(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int a[][]=new int[n][m];
        int rows[]=new int[n];
        int cols[]=new int[m];
        for(int i=0;i<n;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1){
                    rows[i]++;
                    cols[j]++;
                }
                else{
                    rows[i]--;
                    cols[j]--;
                }
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<grid[i].length;j++){
                a[i][j]=rows[i]+cols[j];
            }
        }
        return a;
    }
}