class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        int m=accounts.length;
        int n=accounts[0].length;
        int maxxsum=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                sum=sum+accounts[i][j];
            }
            maxxsum=Math.max(maxxsum,sum);
            sum=0;
        }
        return maxxsum;
    }
}