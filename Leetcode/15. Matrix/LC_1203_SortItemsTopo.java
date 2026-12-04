import java.util.*;

public class LC_1203_SortItemsTopo {
    public static List<Integer> topo(int n, List<Integer>[] edges, int[] groups){
        boolean[] visited = new boolean[n];
        Stack<Integer> topo = new Stack<>();

        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        Arrays.sort(indices, Comparator.comparingInt(i -> groups[i]));


        for (int i : indices){
            if (!visited[i])
                DFS_Postorder(i, visited, topo, edges);
        }

        List<Integer> res = new ArrayList<>();
        while (!topo.isEmpty()){
            res.add(topo.pop());
        }
        return res;

    }

    public static void DFS_Postorder(int s, boolean[] visited, Stack<Integer> topo, List<Integer>[] edges){
        visited[s] = true;
        for (int v: edges[s]){
            if (!visited[v]){
                DFS_Postorder(v, visited, topo, edges);
            }
        }
        // Post order
        topo.push(s);
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        List<Integer>[] edges = new List[n];
        for (int i = 0; i < n; i++){
            edges[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++){
            if (beforeItems.get(i).size() != 0){
                for (int j : beforeItems.get(i)){
                    edges[j].add(i);
                }
            }
        }

        List<Integer> topores = topo(n, edges, group);

        int[] arr = topores.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        System.out.println();
        for (int j : arr){
            System.out.print(j + "");
        }
        Map<Integer, Boolean> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            if (group[arr[i]] == -1)
                continue;

            while (i < n && i - 1 >= 0 && group[arr[i]] == group[arr[i - 1]])
                i++;
            if (i == n) break;
            if (!map.containsKey(group[arr[i]])) {
                map.put(group[arr[i]], true);
            } else {
                return new int[0];
            }
        }
        return arr;
    }
}
