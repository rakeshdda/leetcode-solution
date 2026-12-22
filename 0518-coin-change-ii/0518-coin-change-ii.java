class Solution {
    public int change(int amount, int[] coins) {
         int n= coins.length;

        int[][] t = new int[n+1][amount+1];

        for(int i=0; i<=n; i++){
            Arrays.fill(t[i], -1);
        }
         
         int ways =findMinWays(coins, amount, n, t);

        return ways;
    }
    public int findMinWays(int[] coins,int amount, int n, int [][] t){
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
            return t[n][amount] =  findMinWays(coins, amount- coins[n-1], n, t)+ findMinWays(coins, amount, n-1, t);
        }else{
            return t[n][amount] =findMinWays(coins, amount, n-1, t);
        }
    }
}