class Solution 
{
    void funn(String digits , List<String>res ,  StringBuilder temp , int n , int idx , String[]phone )
    {
        if(idx==n)
        {
            res.add(temp.toString());
            return;
        }
        //je kahi elememnt input ahe te ch index nusar mobie che characters kadle apan 
        String choice= phone[digits.charAt(idx)-'0'];

    for(int j=0;j<choice.length();j++)
    {
        temp.append(choice.charAt(j));

        funn(digits ,  res ,  temp , n , idx+1 , phone);

        temp.deleteCharAt(temp.length()-1);
    }

    }

    public List<String> letterCombinations(String digits) 
    {
        List<String> res=new ArrayList<>();

        if(digits.length()==0)
        {
            return res;
        }

        String []phone={"","","abc","def", "ghi","jkl", "mno", "pqrs", "tuv", "wxyz"};
         
         StringBuilder temp= new StringBuilder();
         int n=digits.length();
         int idx=0;

         funn(digits ,  res ,  temp , n , idx , phone);
         return res;
    }
}