indices.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }
        char[] arr = s.toCharArray();
        for (int root : chars.keySet()) {
            List<Character> ch = chars.get(root);
            List<Integer> idx = indices.get(root);
            Collections.sort(ch);
            Collections.sort(idx);
            for (int i = 0; i < ch.size(); i++) {
                arr[idx.get(i)] = ch.get(i);
            }
        }
        return new String(arr);
    }
    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }
    private void union(int[] parent, int[] rank, int x, int y) {
        int px = find(parent, x), py = find(parent, y);
        if (px == py) return;
        if (rank[px] < rank[py]) {
            parent[px] = py;
        } else if (rank[px] > rank[py]) {
            parent[py] = px;
        } else {
            parent[py] = px;
            rank[px]++;
        }
    }
}