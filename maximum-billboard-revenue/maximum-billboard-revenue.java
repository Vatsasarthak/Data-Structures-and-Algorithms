}
        long[] suff = new long[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            int target = positions[i] + gap - 1;
            int idx = upperBound(positions, i + 1, n, target);
            long take = (long) revenue[i] + suff[idx];
            suff[i] = Math.max(suff[i + 1], take);
        }
        long ans = pref[n];
        for (int i = 0; i < n; i++) {
            int leftIdx = upperBound(positions, 0, i, positions[i] - 2 * gap);
            int rightIdx = upperBound(positions, i + 1, n, positions[i] + 2 * gap - 1);
            long digitalGain = (long) boost * revenue[i];
            ans = Math.max(ans, pref[leftIdx] + digitalGain + suff[rightIdx]);
        }

        return ans;
    }

    private int upperBound(int[] positions, int low, int high, int key) {
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (positions[mid] <= key) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}