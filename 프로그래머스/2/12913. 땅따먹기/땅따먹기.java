class Solution {
    int solution(int[][] land) {
        int N = land.length;
        int[][] dp = new int[N][4];
        dp[0] = land[0];
        for(int i=1; i<N; i++) {
            for(int c=0; c<4; c++) {
                dp[i][c] = land[i][c] 
                    + Math.max(dp[i-1][(c+1)%4], 
                               Math.max(dp[i-1][(c+2)%4], 
                                        dp[i-1][(c+3)%4]));
            }
        }
        return Math.max(dp[N-1][0], 
                        Math.max(dp[N-1][1], 
                                 Math.max(dp[N-1][2], 
                                          dp[N-1][3])));
    }
}