class Solution {
    public int[] bestTower(int[][] towers, int[] center, int radius) {
        int cx = center[0], cy = center[1];
        
        int best_q = -1;
        int best_x = -1, best_y = -1;

        for (int[] t : towers) {
            int x = t[0], y = t[1], q = t[2];
            int dist = Math.abs(x - cx) + Math.abs(y - cy);

            if (dist <= radius) {
                if (q > best_q ||
                   (q == best_q && 
                   (x < best_x || (x == best_x && y < best_y)))) {
                    
                    best_q = q;
                    best_x = x;
                    best_y = y;
                }
            }
        }

        return best_q == -1 ? new int[]{-1, -1} : new int[]{best_x, best_y};
    }
}