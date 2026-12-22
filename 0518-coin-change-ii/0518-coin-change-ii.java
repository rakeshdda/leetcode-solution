class Solution {
    public int change(int amount, int[] coins) {
         int n= coins.length;

        int[][] t = new int[n+1][amount+1];

        for(int i=0; i<=n; i++){
            Arrays.fill(t[i], -1);
        }
         
         int ways =findWays(coins, amount, n, t);

        return ways;
    }
    public int findWays(int[] coins,int amount, int n, int [][] t){
        if(n==0){
            if(amount ==0){
                return 1;
            }
            return 0;
        }

        if(t[n][amount] != -1){
            return t[n][amount];
        }

        if(coins[n-1] <= amount){
            return t[n][amount] =  findWays(coins, amount- coins[n-1], n, t)+ findWays(coins, amount, n-1, t);
        }else{
            return t[n][amount] =findWays(coins, amount, n-1, t);
        }
    }
}