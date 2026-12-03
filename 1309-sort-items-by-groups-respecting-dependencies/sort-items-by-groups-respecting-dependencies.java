class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++)
            if (group[i] == -1) group[i] = m++;

        List<Integer>[] items = new List[n], groups = new List[m];
        Arrays.setAll(items, i -> new ArrayList<>());
        Arrays.setAll(groups, i -> new ArrayList<>());

        for (int i = 0; i < n; i++)
            for (int b : beforeItems.get(i)) {
                items[b].add(i);
                if (group[b] != group[i]) groups[group[b]].add(group[i]);
            }

        List<Integer> itemOrder = topoSort(items), groupOrder = topoSort(groups);
        if (itemOrder.size() < n || groupOrder.size() < m) return new int[0];

        List<Integer>[] members = new List[m];
        Arrays.setAll(members, i -> new ArrayList<>());
        for (int i : itemOrder) members[group[i]].add(i);

        int[] res = new int[n];
        int k = 0;
        for (int g : groupOrder)
            for (int i : members[g]) res[k++] = i;
        return res;
    }

    private List<Integer> topoSort(List<Integer>[] graph) {
        int[] indegree = new int[graph.length];
        for (List<Integer> edges : graph)
            for (int v : edges) indegree[v]++;

        List<Integer> order = new ArrayList<>();
        for (int i = 0; i < graph.length; i++)
            if (indegree[i] == 0) order.add(i);

        for (int i = 0; i < order.size(); i++)   // the list doubles as the queue
            for (int v : graph[order.get(i)])
                if (--indegree[v] == 0) order.add(v);

        return order;
    }
}