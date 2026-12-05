class Solution {
    Integer[][][] memo;
    private static final int MOD = 1000000007;

    public int checkRecord(int n) {
        memo = new Integer[n+1][2][3];
        return helper(n,0,0);
    }

    private int helper(int n, int abs, int late){
        if(n == 0) return 1;
        if(memo[n][abs][late] != null) return memo[n][abs][late];
        int res = 0;
        res = (res + helper(n-1,abs,0)) % MOD;
        if(abs == 0){
            res = (res + helper(n-1,abs+1,0)) % MOD;
        }
        if(late < 2){
            res = (res + helper(n-1,abs,late+1)) % MOD;
        }
        memo[n][abs][late] = res;
        return res;
    }
}