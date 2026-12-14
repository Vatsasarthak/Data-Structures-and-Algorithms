class Solution {
    private static final int DRAW = 0;
    private static final int MOUSE_WIN = 1;
    private static final int CAT_WIN = 2;

    public int catMouseGame(int[][] graph) {
        int n = graph.length;
        // result[mouse][cat][turn]: turn = 0 -> Mouse's turn, turn = 1 -> Cat's turn
        int[][][] result = new int[n][n][2];
        // degree[mouse][cat][turn]: count of legal outgoing moves from this state
        int[][][] degree = new int[n][n][2];

        for (int m = 0; m < n; m++) {
            for (int c = 1; c < n; c++) {
                degree[m][c][0] = graph[m].length;
                int catMoves = 0;
                for (int nextC : graph[c]) {
                    if (nextC != 0) {
                        catMoves++;
                    }
                }
                degree[m][c][1] = catMoves;
            }
        }

        Queue<int[]> queue = new ArrayDeque<>();

        // Base terminal states:
        // 1) Mouse at hole 0 -> Mouse wins (for any cat != 0 and either turn)
        for (int c = 1; c < n; c++) {