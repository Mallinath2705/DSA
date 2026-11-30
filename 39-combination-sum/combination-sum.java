class Solution 
{

    void funn(int[]candidates , List<List<Integer>> res , List<Integer> temp ,  int idx , int n , int sum , int target)
    {
        if(idx==n)
        {
            if(sum==target)
            {
            res.add(new ArrayList(temp));
            }
        return;

        }

            funn(candidates , res , temp , idx+1 , n , sum , target);  // element n ghyaych call ahe he reccurssion la 


            if(candidates[idx]+sum <=target)
            {
                temp.add(candidates[idx]);
                sum+=candidates[idx];

                    //ith sarkh sarkh apan tech tech element ghet ahot repeat so ith apan idx+1 kel nahi
                    funn(candidates , res , temp , idx , n , sum , target);

                    temp.remove(temp.size()-1);

                    sum-=candidates[idx];

            }

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) 
    {
        List<List<Integer>>res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        int idx=0;
        int sum=0;
        int n=candidates.length;

        if(n==0)
        {
            return res;
        }    

    funn(candidates , res , temp , idx , n , sum , target);

    return res;
    }
}