
class Solution 
{
    int [][] directions={{-1,0}, {1,0}, {0,-1}, {0,1}};

    boolean isvalidfunn(int i, int j, int n, int m)
    {
        if(i<0 || i>=n || j<0 || j>=m)
        {
            return false;
        }
        return true;
    }

    public int orangesRotting(int[][] grid) 
    {
        int n=grid.length;
        int m=grid[0].length;

        int fresh=0;
        int time=0;
        int i, j;

        Queue<int []> q = new LinkedList<>();

        for(i=0; i<n; i++)
        {
            for(j=0; j<m; j++)
            {
                if(grid[i][j]==2)
                {
                    q.offer(new int[]{i,j});
                    grid[i][j]=-1;// offer kelya vr visited ahe mhnun tyala lagech -1 set kel 
                }
                else if(grid[i][j]==1)
                {
                    fresh++;
                }
            }
        }

        while(!q.isEmpty() && fresh>0)
        {
            int s=q.size();

            while(s>0)
            {
                int[] curr=q.poll();

                int row=curr[0];
                int col=curr[1];

                for(int[] d : directions)
                {
                    int nr=row+d[0];  //nr mhnje next row
                    int nc=col+d[1]; //nc mhnje next coloumn

                    if(isvalidfunn(nr,nc,n,m) && grid[nr][nc]==1)
                    {
                        grid[nr][nc]=-2;
                        fresh--;

                        q.offer(new int[]{nr,nc});
                    }
                }

                s--;
            }

            time++;
        }

        return fresh==0 ? time : -1;
    }
}
