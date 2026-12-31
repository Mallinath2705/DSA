class Solution {
    public int[] intersect(int[] nums1, int[] nums2) 
    {
        HashMap<Integer , Integer> hashmapp=new HashMap<>();

        for(int i=0;i<nums1.length;i++)
        {
            int j=nums1[i];
            hashmapp.put(j , hashmapp.getOrDefault(j , 0)+1);
        }
        ArrayList<Integer> check=new ArrayList<>();

        for(int i=0;i<nums2.length;i++)
        {
            int j = nums2[i];
            if(hashmapp.containsKey(j) && hashmapp.get(j) > 0)
            {
                check.add(j);
                hashmapp.put(j, hashmapp.get(j) - 1);
            }
        }

        int n=check.size();
        int []intersection=new int[n];
        for(int i=0;i<n;i++)
        {
            intersection[i]=check.get(i);
        }
        
        return intersection;
    }
}