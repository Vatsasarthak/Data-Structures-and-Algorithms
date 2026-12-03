}
        
        ans = new ArrayList<>();
        visited = new boolean[n];
        
   
        dfs(0, -1, -1);
        
     
        Collections.sort(ans);

        if (mismatch(0)) {
            ans = new ArrayList<>();
            ans.add(-1);
        }
        return ans;
    }

 
    boolean mismatch(int u){
        return ((flips[u] % 2 == 0) && s.charAt(u) != t.charAt(u))
                    || ((flips[u] % 2 == 1) && s.charAt(u) == t.charAt(u));
            adjList[edge[1]].add(new int[] { edge[0], i });
            adjList[edge[0]].add(new int[] { edge[1], i });
            int[] edge = edges[i];
        for (int i = 0; i < edges.length; i++) {
            adjList[i] = new ArrayList<>();
        for (int i = 0; i < n; i++)
        adjList = new ArrayList[n];
   
        
        flips = new int[n];
        t = target;
        s = start;
    public List<Integer> minimumFlips(int n, int[][] edges, String start, String target) {

    String t;
    String s;
    ArrayList<Integer> ans;
    int[] flips;
    ArrayList<int[]>[] adjList;
    boolean[] visited;
class Solution {