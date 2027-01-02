class Solution {
    public int[] shuffle(int[] nums, int n) 
    {
        int x=0;
        int y=n;

        int []ans= new int[2*n];
        int k=0;
        for(int i=0;i<n;i++)
        {
            if(x < n && y < 2*n)
            {
             ans[k]=nums[x];
             ans[k+1]=nums[y];
             x++;
             y++;
             k+=2;
            }
        }
        return ans;
    }
}