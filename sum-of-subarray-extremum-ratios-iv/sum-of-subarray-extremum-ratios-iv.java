stk[top++] = i;
        }

        int gmax = 0;
        for (int x : nums) gmax = Math.max(gmax, x);

        long ans = (long) n * (n + 1) / 2;               
            Rm[i] = top == 0 ? n : stk[top - 1];
            while (top > 0 && nums[stk[top - 1]] >= nums[i]) top--;
        for (int i = n - 1; i >= 0; i--) {
        top = 0;
        }
            stk[top++] = i;
            Lm[i] = top == 0 ? -1 : stk[top - 1];
            while (top > 0 && nums[stk[top - 1]] > nums[i]) top--;
        for (int i = 0; i < n; i++) {
        int top = 0;
        int[] Lm = new int[n], Rm = new int[n], stk = new int[n];
      

                st[k][i] = Math.max(st[k - 1][i], st[k - 1][i + (1 << (k - 1))]);
            for (int i = 0; i + (1 << k) <= n; i++)
        for (int k = 1; k < LOG; k++)
        st[0] = nums.clone();
     
        int[][] st = new int[LOG][n];

        while ((1 << LOG) <= n) LOG++;
        int LOG = 1;
        int n = nums.length;
    public long extremumRatioSum(int[] nums) {
class Solution {