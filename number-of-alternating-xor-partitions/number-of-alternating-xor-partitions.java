class Solution {
    public int alternatingXOR(int[] nums, int target1, int target2) {
        int MOD = 1_000_000_007;
        Map<Integer, Long> map1 = new HashMap<>();
        Map<Integer, Long> map2 = new HashMap<>();

        int px = 0;
        long ways1 = 0, ways2 = 0;

        for (int val : nums) {
            px ^= val;

            long newWays1 = map2.getOrDefault(px ^ target1, 0L);
            if (px == target1) newWays1 = (newWays1 + 1) % MOD;

            long newWays2 = map1.getOrDefault(px ^ target2, 0L);

            map1.put(px, (map1.getOrDefault(px, 0L) + newWays1) % MOD);
            map2.put(px, (map2.getOrDefault(px, 0L) + newWays2) % MOD);

            ways1 = newWays1;
            ways2 = newWays2;
        }

        return (int) ((ways1 + ways2) % MOD);
    }
}