class Solution {
    public int firstUniqChar(String s) 
    {
     char []ch = s.toCharArray();
     for(int i=0;i<ch.length;i++)
     {
        boolean found=false;
        for(int j=0;j<ch.length;j++)
        {
            if(i!=j && ch[i]==ch[j])
            {
                found=true;
                break;
            }  
        }
        if(found==false)
        {
            return i;
        }

     }
     return -1;

    }
}