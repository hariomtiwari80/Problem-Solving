class Solution {

    int[][][] dp;
    public int removeBoxes(int[] boxes) {
        int n = boxes.length;


     
        
         dp = new int[n][n][n+1];

        for(int i = 0;i < n;i++){
            for(int j = 0;j < n;j++) Arrays.fill(dp[i][j] ,-1); 
        }

        return solve(boxes ,0 ,n-1 ,0);
    }

    public int solve(int[] boxes ,int i ,int j ,int k){
        if(i == j) return (k+1)*(k+1);
        if(i > j) return 0;

        if(dp[i][j][k] != -1) return dp[i][j][k]; 
        int cnt = k;

        int idx = j;

        while(i < idx && boxes[idx] == boxes[idx-1]){
            idx -= 1;
            cnt += 1;
        }
        int ans = (cnt+1)*(cnt+1) + solve(boxes,i ,idx-1 ,0);

        for(int m = i;m < idx;m++){
            if(boxes[m] == boxes[j]){
                ans = Math.max(ans ,solve(boxes ,m+1 ,idx-1 ,0)+solve(boxes ,i ,m ,cnt+1));
            }
        }

        return dp[i][j][k] = ans;
    }
}