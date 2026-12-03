int[] itemOrder = topo(itemGraph, itemIn, n);
        int[] groupOrder = topo(groupGraph, groupIn, G);
        if (itemOrder.length == 0 || groupOrder.length == 0) return new int[0];

        List<Integer>[] bucket = new ArrayList[G];
        for (int i = 0; i < G; i++) bucket[i] = new ArrayList<>();
        for (int item : itemOrder) bucket[group[item]].add(item);

        int[] res = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            for (int item : bucket[g]) res[idx++] = item;
        }
        return res;
    }

    private int[] topo(List<Integer>[] graph, int[] indeg, int size) {
        int[] order = new int[size];
        int head = 0, tail = 0;
        for (int i = 0; i < size; i++) {
            if (indeg[i] == 0) order[tail++] = i;
        }
        while (head < tail) {
            int u = order[head++];
            for (int v : graph[u]) {

        }
            }
                }
                    groupIn[group[i]]++;
                if (group[b] != group[i]) {
                    groupGraph[group[b]].add(group[i]);
                itemIn[i]++;