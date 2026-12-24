}
            preRatio[j + 1] = preRatio[j] + (double) rightMax / rightMin;
            preMax[j + 1] = preMax[j] + rightMax;
            preInvMin[j + 1] = preInvMin[j] + 1.0 / rightMin;

            rMin[j] = rightMin;
            rMax[j] = rightMax;

            rightMin = Math.min(rightMin, nums[mid + 1 + j]);
            rightMax = Math.max(rightMax, nums[mid + 1 + j]);
        for(int j = 0; j < m; j++) {

        int rightMin = Integer.MAX_VALUE;
        int rightMax = Integer.MIN_VALUE;

        double[] preInvMin = new double[m + 1];
        double[] preRatio = new double[m + 1];
        double[] preMax = new double[m + 1];

        int[] rMin = new int[m];
        int[] rMax = new int[m];

        int m = r - mid;
        double res = 0.0;
        int mid = (l + r) / 2;

    public double helper2(int[] nums, int l, int r) {
class Solution {


        int leftMax = Integer.MIN_VALUE;
        int leftMin = Integer.MAX_VALUE;