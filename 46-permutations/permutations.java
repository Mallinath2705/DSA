class Solution {
    void funn(int[]nums , List<List<Integer>>res , List<Integer>temp , int n , int idx , boolean[]visited)
    {
        if(idx==n)
        {
            res.add(new ArrayList<>(temp));
            return;
        }

        for(int i=0;i<n;i++)
        {
            if(visited[i]==false)
            {
            temp.add(nums[i]);

            visited[i]=true;
            funn(nums , res , temp , n ,idx+1 ,  visited);

            temp.remove(temp.size()-1);
            visited[i]=false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) 
    {
        List<List<Integer>> res=new ArrayList<>();
        ArrayList<Integer> temp=new ArrayList<>();
        int idx=0;
        int n=nums.length;
        boolean[] visited=new boolean[n];
           if(n==0)
           {
            return res;
           } 

           funn(nums , res , temp , n , idx , visited);

           return res;
    }
}