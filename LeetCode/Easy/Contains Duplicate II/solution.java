
import java.util.*;

class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) 
    {
        HashSet<Integer> sett = new HashSet<>();

        if(k == 0)
        {
            return false;
        }
        for(int i = 0; i < nums.length; i++)
        {
            if(sett.contains(nums[i]))
            {
                return true;
            }

            if(i >= k)
            {
                sett.remove(nums[i-k]);
            }

            sett.add(nums[i]);
        }

        return false;
    }
}

/*
ME SODAVLEL AHE HE BUT ITS BRUTE FORCE APPROACH !
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int abss = Math.abs(i - j);

                if (nums[i] == nums[j] && abss <= k) {
                    return true;
                }
            }
        }
        return false;
    }
}

 */