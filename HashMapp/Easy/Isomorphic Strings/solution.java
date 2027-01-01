class Solution {
    public boolean isIsomorphic(String s, String t) 
    {
        HashMap<Character ,  Character > mapp1=new HashMap<>();
        HashMap<Character ,  Character > mapp2=new HashMap<>();

        if(s.length()!=t.length())
        {
            return false;
        }

        for(int i=0;i<s.length();i++)
        {
            if(mapp1.containsKey(s.charAt(i)))
            {
                if(mapp1.get(s.charAt(i))!=t.charAt(i))
                {
                    return false;
                }
            }
            else if(mapp2.containsKey(t.charAt(i)))
            {
                if(mapp2.get(t.charAt(i))!=s.charAt(i))
                {
                    return false;
                }
            }
            else
            {
                mapp1.put(s.charAt(i),t.charAt(i));
                mapp2.put(t.charAt(i),s.charAt(i));
            }
        }

        return true;
    }
}