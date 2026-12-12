class Solution {

    public int climb(int i,int []cost,int n,int dp[]){


        if(i>=n)
            return 0;

        if(dp[i]!=-1)
         return dp[i];
        

        dp[i]=cost[i]+Math.min(climb(i+1,cost,n,dp),climb(i+2,cost,n,dp));
        return dp[i];
    }
    public int minCostClimbingStairs(int[] cost) {
        int n=cost.length;
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
       int start0= climb(0,cost,n,dp);
       int start1= climb(1,cost,n,dp);

       return Math.min(start0,start1);


    }  
}
