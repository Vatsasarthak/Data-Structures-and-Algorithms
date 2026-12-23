class Solution {
    public int countSubarrays(int[] A) {
        return A.length - (int) Arrays.stream(A).distinct().count();
    }
}