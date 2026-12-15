class Solution 
{
    int []x={-1 , 1 , 0 , 0};
    int []y={0 , 0 , -1 , 1};
    
    boolean isvalidfunn(int i , int j , int n , int m)
    {
        if(i < 0 || i >= n || j < 0 || j >= m)
        {
            return false;
        }
        return true;
    }



    void dfs(char[][] grid ,int i , int j , int n , int m , boolean[][]visited )
    {
        visited[i][j]=true;

        for(int k=0;k<4;k++)
        {
            int row = i +x[k];
            int col=j+y[k];

            if(isvalidfunn(row , col , n , m ) && grid[row][col] =='1' && visited[row][col]==false)
            {
                dfs(grid , row , col , n , m , visited);
            }
        }
      return;
    }

    public int numIslands(char[][] grid) 
    {
        int n=grid.length;
        int m=grid[0].length;
        int res=0;
        int i,j;

        boolean[][] visited=new boolean[n][m];

        for(i=0;i<n;i++)
        {
            for(j=0;j<m;j++)
            {
                if(grid[i][j]=='1'  && visited[i][j]==false)
                {
                    dfs(grid ,i , j , n , m , visited );
                    res++;
                }
            }
        }     

        return res;
    }
}