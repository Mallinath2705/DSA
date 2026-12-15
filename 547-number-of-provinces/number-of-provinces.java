class Solution 
{       
    void dfs(int i , int[][]isConnected , boolean[]visited , int n)
    {
        visited[i]=true;

        for(int j=0;j<n;j++)
        {
            if(isConnected[i][j]==1 && !visited[j])
            {
                dfs(j , isConnected , visited , n) ;
            }
        }
        return;
    }
    public int findCircleNum(int[][] isConnected) 
    {
        int n=isConnected.length;
        boolean[]visited=new boolean[n];
        int res=0;

        for(int i=0;i<n;i++)
        {
            if(visited[i]==false)
            {
                dfs(i , isConnected , visited , n);
                res++;
            }
        }
        return res;
    }
}