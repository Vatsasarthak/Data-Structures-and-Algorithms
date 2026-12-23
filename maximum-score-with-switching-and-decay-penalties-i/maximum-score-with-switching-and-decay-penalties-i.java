class Solution {
    public long maxScore(int[][] events, int[][] cost, int[] decay) {
        int n = events.length;
        int[][] hx = new int[3][n];
        long[][] hy = new long[3][n];
        int[] lo = new int[3], hi = new int[3];
        long[] p = new long[3], f = new long[3];
        for (int i = 0; i < n; i++) {
            long[] nf = new long[3];
            for (int s = 0; s < 3; s++) {
                int p1 = (s + 1) % 3, p2 = (s + 2) % 3;
                long b = i > 0 ? Math.max(f[p1] - cost[p1][s], f[p2] - cost[p2][s]) : 0;
                long v = events[i][s], d = decay[s];
                if (d == 0) {
                    nf[s] = Math.max(b, f[s]) + v;
                    continue;
                }
                long c = b - p[s] - d * i * (i - 1) / 2;
                int[] x = hx[s];
                long[] y = hy[s];
                int l = lo[s], r = hi[s];
                while (r - l >= 2 && (double) (y[r - 2] - y[r - 1]) * (i - x[r - 1]) >= (double) (y[r - 1] - c) * (x[r - 
                1] - x[r - 2])) {
                    r--;
                }
                x[r] = i;
                y[r++] = c;
                p[s] += v;
                while (r - l >= 2 && d * x[l] * i + y[l] <= d * x[l + 1] * i + y[l + 1]) {
                    l++;
                }
                lo[s] = l;
                hi[s] = r;
                nf[s] = p[s] - d * i * (i + 1) / 2 + d * x[l] * i + y[l];
            }
            f = nf;
        }
        long res = Math.max(f[0], Math.max(f[1], f[2]));
        return res;
    }
}