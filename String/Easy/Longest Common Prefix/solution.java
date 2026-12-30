class Solution {
    public String longestCommonPrefix(String[] strs) 
    {
           StringBuilder res=new StringBuilder();
            String firstword=strs[0];
          for(int i=0;i<firstword.length();i++)
          {   
            boolean decision=true;
            
            for(int j=1;j<strs.length;j++)
            {
                if(i>=strs[j].length() || firstword.charAt(i)!=strs[j].charAt(i))
                {
                    decision=false;
                    break;
                }
            }
            if(decision==true)
            {
                res.append(firstword.charAt(i));
            }
            else
            {
                break;
            }
          }
          return res.toString();
    }
}