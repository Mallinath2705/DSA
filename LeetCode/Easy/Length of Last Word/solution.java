class Solution {
    public int lengthOfLastWord(String s) 
    {
        int n=s.length();
        int lengthh=0;

        for(int i=n-1; i>=0 ; i--)
        {
            if(s.charAt(i)==' ')
            {
                if(lengthh>0)
                {
                    break;
                }
                continue;
            }
            lengthh++;
        }
        return lengthh;
    }
}