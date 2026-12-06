suf[n] = BigInteger.ONE.shiftLeft(O);

        for (int i = n - 1; i >= 0; i--) {
            suf[i] = suf[i + 1].or(
                suf[i + 1].shiftLeft(W + nums[i])
            );
        }

        int ans = 1;

        for (int a = 0; a <= n; a++) {
            BigInteger even = pre[a].and(suf[a]);

            ans = Math.max(
                ans,
                2 * ((even.bitLength() - 1) / W)
            );

            if (a < n) {
                BigInteger odd = pre[a].and(suf[a + 1]);

                ans = Math.max(
                    ans,
                    2 * ((odd.bitLength() - 1) / W) + 1
                );
            }
        }

        return ans;
    }
}