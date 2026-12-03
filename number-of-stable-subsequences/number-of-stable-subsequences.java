class Solution {
    public int countStableSubsequences(int[] nums) {
        long mod =  1000000007;
        long strict1[] = new long[2];
        long strict2[] = new long[2];

        for(int i = 0 ; i < nums.length  ; i++){
            int p = (nums[i] % 2);
            int opp = 1  - p;
            long add1 = (1 + strict1[opp] + strict2[opp]) % mod;
            long add2 = strict1[p];

            strict1[p] = (strict1[p] + add1) % mod;
            strict2[p] = (strict2[p] + add2) % mod;
        }

        long ans = (strict2[1] + strict2[0] + strict1[0] + strict1[1]) % mod;

        return (int) ans;
    }
}