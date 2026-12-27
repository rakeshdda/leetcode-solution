class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n= text1.length();
        int m= text2.length();

        int [][] t= new int[n+1][m+1];

        for(int[] row: t ){
            Arrays.fill(row, -1);
        }

        return findLength(text1, text2, n, m, t);
    }
    public int findLength(String x, String y, int n, int m, int [][] t){
        if(n==0 || m==0){
            return 0;
        }
        if(t[n][m] != -1){
            return t[n][m];
        }

        if(x.charAt(n-1) == y.charAt(m-1)){
            return t[n][m]= 1+ findLength(x, y, n-1, m-1, t);
        }else{
            return t[n][m] = Math.max(findLength(x, y, n-1, m, t), findLength(x,y, n, m-1, t));
        }
    }
}