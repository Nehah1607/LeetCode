class Solution 
{
    public boolean checkIfPangram(String sentence) 
    {
       for(int i='a';i<='z';i++)
       {
        boolean found=false;
        for(int j=0;j<sentence.length();j++)
        {
            char ch=sentence.charAt(j);
            if(ch==i)
            {
                found=true;
                break;
            }
        }
        if(found==false)
        {
            return false;
        }
       }
       return true; 
    }
}