## 01. Dijkstra Algorithm

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/implementing-dijkstra-set-1-adjacency-matrix/1?utm_source=chatgpt.com)

### Problem Description

**Task:** Given a connected, weighted, undirected graph with V vertices and no negative edge weights, represented by an adjacency list adj[][][], and a source vertex src, calculate the shortest distance from src to every vertex in the graph. Each adj[u] contains pairs [v, wt], where v is an adjacent vertex and wt is the weight of the edge connecting vertices u and v.Return an array of integers where the ith element represents the shortest distance from the source vertex src to vertex i.Note: It is guaranteed that all the shortest distance will fit in a 32-bit integer.Examples:Input: adj[][][] = [[[1, 1], [2, 6]], [[0, 1], [2, 3]], [[0, 6], [1, 3]]], src = 2

#### Examples

##### Example 1

- **Output:**
```text
[0, 4, 8, 10, 10]
```
- **Explanation:** Shortest Paths: For 0 to 1 minimum distance will be 4. By following path 0 - > 1 For 0 to 2 minimum distance will be 8. By following path 0 - > 2 For 0 to 3 minimum distance will be 10. By following path 0 - > 2 - > 3 For 0 to 4 minimum distance will be 10. By following path 0 - > 1 - > 4

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O((V + E) log V)
- **Expected Auxiliary Space Complexity:** O(V)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-11-29 01:13:12
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {

        int V = adj.size(); // V = 3

        int[] dist = new int[V];
        // Initially: [INF, INF, INF]

        Arrays.fill(dist, Integer.MAX_VALUE);
        // Sabhi distances infinity set hongi

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        // Queue mein {vertex, distance} store hoga
        // Minimum distance wali entry pehle niklegi

        dist[src] = 0;
        // src = 2, so dist = [INF, INF, 0]

        pq.offer(new int[]{src, 0});
        // pq = [{2, 0}]

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            // Iteration 1: curr = {2, 0}

            int node = curr[0];
            // node = 2

            int distance = curr[1];
            // distance = 0

            if (distance != dist[node]) {
                continue;
            }
            // Agar queue entry purani hai, toh skip karenge

            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbour = edge.get(0);
                // Vertex 2 ke neighbours: 0 and 1

                int weight = edge.get(1);
                // 2 -> 0 weight = 6
                // 2 -> 1 weight = 3

                int newDist = distance + weight;

                if (newDist < dist[neighbour]) {
                    dist[neighbour] = newDist;
                    pq.offer(new int[]{neighbour, newDist});
                }
            }

            // Vertex 2 process hone ke baad:
            // dist = [6, 3, 0]
            // pq = [{1, 3}, {0, 6}]

            // Iteration 2: curr = {1, 3}
            // Vertex 1 ke neighbours: 0 (weight 1), 2 (weight 3)
            // 1 -> 0: newDist = 3 + 1 = 4
            // 4 < dist[0] (6), so dist[0] = 4
            // Queue mein {0, 4} add hoga
            // 1 -> 2: newDist = 3 + 3 = 6
            // 6 < dist[2] (0) false, no update
            // dist = [4, 3, 0]
            // pq = [{0, 4}, {0, 6}]

            // Iteration 3: curr = {0, 4}
            // Vertex 0 ke neighbours: 1 (weight 1), 2 (weight 6)
            // 0 -> 1: newDist = 4 + 1 = 5
            // 5 < dist[1] (3) false
            // 0 -> 2: newDist = 4 + 6 = 10
            // 10 < dist[2] (0) false
            // dist remains [4, 3, 0]

            // Iteration 4: curr = {0, 6}
            // distance = 6, but dist[0] = 4
            // 6 != 4, so continue skips this stale entry
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int d : dist) {
            result.add(d);
        }
        // result = [4, 3, 0]

        return result;
    }
}
```

*Generated on: 29/11/2026, 1:13:37 am*