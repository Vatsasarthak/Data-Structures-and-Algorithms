queriesToProcess.sort(Comparator.comparingInt(Query::end));

        }
        for(int i = 0; i < queries.length; i ++) {
            queriesToProcess.add(new Query(queries[i][1], queries[i][0], i));

        List<Query> queriesToProcess = new ArrayList<>();
    public long[] countSubarrays(int[] nums, int[][] queries) {


    }
        return query(b1, index) * index - query(b2, index);
    long prefSum(long[] b1, long b2[], int index) {
    }

        }
        return sum;
            index -= index & (-index);
            sum += bit[index];
        while(index > 0) {
        long sum = 0;

    long query(long[] bit, int index) {
    }
        }
            index += index & (-index);
            bit[index] += val;
        while(index < n) {

    void update(long [] bit, int index, int val) {
        int n = bit.length;
    }
        return Math.abs(a);
        }
            a = temp;
            int temp = b;
            b = a % b;
    public static int computeGCD(int a, int b) {
        while (b != 0) {
    record IndexedGcdAnd(int gcd, int bitwiseAnd, int start, int end) {}

class Solution {
    record Query(int end, int start, int index) {}