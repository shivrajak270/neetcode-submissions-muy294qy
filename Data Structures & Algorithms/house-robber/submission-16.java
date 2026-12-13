class Solution {

    public int robbing(int dp[],int nums[],int i,int n){
        if(i>n-1){
            return 0;
        }
        if(dp[i]!=-1)
          return dp[i];

        int rob=nums[i]+robbing(dp,nums,i+2,n);
        int norob=robbing(dp,nums,i+1,n);
        dp[i]=Math.max(rob,norob);

        return dp[i];
    }
    public int rob(int[] nums) {
                int n=nums.length;


        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);

        return robbing(dp,nums,0,n);
    }
}
