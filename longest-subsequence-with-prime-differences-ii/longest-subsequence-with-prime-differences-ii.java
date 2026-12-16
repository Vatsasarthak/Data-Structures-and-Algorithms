class Solution {
    static final int M = 10_000_000;
    static final boolean[] np = new boolean[M + 2];
    static {
        np[0] = np[1] = true;
        for (int i = 2; i * i <= M; i++)
            if (!np[i])
                for (int j = i * i; j <= M; j += i)
                    np[j] = true;
    }

    public int longestGoodSubsequence(int[] A) {
        int n = A.length, res = 0;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++)
                if (!np[Math.abs(A[i] - A[j])])
                    dp[i] = Math.max(dp[i], dp[j] + 1);
            res = Math.max(res, dp[i]);
        }
        return res;
    }
}