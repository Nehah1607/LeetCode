class Solution {
    public int maximumWealth(int[][] accounts) 
    {
        int Totalwealth[]=new int[accounts.length];
        int maxWealth=0;
        
        for(int i=0;i<accounts.length;i++)
        {
            int sum=0;
            for(int j=0;j<accounts[i].length;j++)
            {
                sum+=accounts[i][j];
            }
            Totalwealth[i]=sum;
        }
        for(int i=0;i<Totalwealth.length;i++)
        {
            if(Totalwealth[i]>maxWealth)
            {
                maxWealth=Totalwealth[i];
            }
        }
        return maxWealth;
    }
}