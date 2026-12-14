class Solution {

    int robhouse(int nums[],int i,int n,int dp[]){
        if(i>n)
        return 0;

        if(dp[i]!=-1)
          return dp[i];

        int rob=nums[i]+robhouse(nums,i+2,n,dp);
        int norob=robhouse(nums,i+1,n,dp);

        dp[i]= Math.max(rob,norob);
        return dp[i];
    }


    public int rob(int[] nums) {
        int n=nums.length-1;
        if(n==0)
         return nums[0];

         int dp1[]=new int[n+2];
         int dp2[]=new int[n+2];
         Arrays.fill(dp1,-1);
           Arrays.fill(dp2,-1);
          

        int one=robhouse(nums,0,n-1,dp1);
        int two=robhouse(nums,1,n,dp2);

        return Math.max(one,two);
        
    }
}
