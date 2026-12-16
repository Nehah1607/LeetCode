class Solution {
    public int majorityElement(int[] nums) 
    {
        int count =1;
        int maxTimesRepeated=0;
        int maxRepeatedValue=nums[0];
        Arrays.sort(nums);
        for(int i=0;i<nums.length-1;i++)
        {
            if(nums[i]==nums[i+1])
            {
                count++;
            }
            else
            {
                count=1;
            }
            if(count>maxTimesRepeated)
            {
                 maxTimesRepeated=count;
                 maxRepeatedValue=nums[i];
            }
            }
        return maxRepeatedValue;
    }
}