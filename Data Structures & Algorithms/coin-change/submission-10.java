class Solution {
    public int changecount(int []coins,int amount, int i,int sum,int count){

        if(sum==amount){
            return count;
        }

        if(sum> amount || i>=coins.length){
           return  Integer.MAX_VALUE;
        }
        int consider=changecount(coins,amount,i,sum+coins[i],count+1);
        int noconsider=changecount(coins,amount,i+1,sum,count);

        return Math.min(consider,noconsider);   
    }
    public int coinChange(int[] coins, int amount) {
        int ans= changecount(coins,amount,0,0,0);
        if(ans==Integer.MAX_VALUE)
          return -1;

         return ans; 

        
    }
}
