class Solution 
{
    public int missingNumber(int[] nums) 
    {
        for (int j=0;j<=nums.length;j++)
        {
            boolean found = false;
            for(int i=0;i<nums.length;i++)
            {
                if(nums[i]==j)
                {
                    found = true;
                    break;
                }
            }
               if (found==false)
               {
                return j;
               }
            }
        return -1; 
    }  
}