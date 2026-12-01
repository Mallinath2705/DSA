class Solution 
{
    void funn(String s, List<String> temp, List<List<String>> res, int idx, int n)
    {
        // Base Case
        if(idx == n)
        {
            res.add(new ArrayList<>(temp));
            return;
        }

        // Try all possible substrings
        for(int i = idx; i < n; i++)
        {
            String str = s.substring(idx, i + 1);

            // Check palindrome
            if(isPalindrome(str))
            {
                temp.add(str);

                funn(s, temp, res, i + 1, n);

                // Backtracking
                temp.remove(temp.size() - 1);
            }
        }
    }

    boolean isPalindrome(String s)
    {
        int left = 0;
        int right = s.length() - 1;

        while(left < right)
        {
            if(s.charAt(left) != s.charAt(right))
                return false;

            left++;
            right--;
        }

        return true;
    }

    public List<List<String>> partition(String s) 
    {
        int n = s.length();

        List<String> temp = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();

        funn(s, temp, res, 0, n);

        return res;
    }
}