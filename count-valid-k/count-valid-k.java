class Solution {
    public int countValidStrings(int n, int k) {
        long m = 1000000007L, r = 1L, b = 25L;
        int e = n - k, i;
        for (i = 0; i < k; i++) {
            r = (r * 26L) % m;
        }
        while (e > 0) {
            if ((e & 1) != 0) {
                r = (r * b) % m;
            }
            b = (b * b) % m;
            e >>= 1;
        }
        return (int) r;
    }
}