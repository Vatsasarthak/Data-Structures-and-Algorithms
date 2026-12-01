public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        n = nums.length;
        b1 = new long[n + 1];
        b2 = new long[n + 1];

        for (int i = 0; i < n; i++) {
            upd(i, nums[i]);
        }

        List<Long> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int idx = q[1];
                int v = q[2];
                long d = (long) v - nums[idx];
                nums[idx] = v;
                upd(idx, d);
            } else {
                int l = q[1];
                int r = q[2];
                long[] right = qry(r + 1);
                long[] left = qry(l);
                long s = right[0] - left[0];
                long ws = right[1] - left[1];
                res.add(ws - (long) l * s);
            }
        }

        return res;
    }
}