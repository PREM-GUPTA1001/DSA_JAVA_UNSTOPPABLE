## 01. Bellman-ford Algorithm

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/distance-from-the-source-bellman-ford-algorithm/1?utm_source=chatgpt.com)

### Problem Description

**Task:** Given a weighted graph with V vertices numbered from 0 to V-1 and edges, represented by a 2d array edges[][], where edges[i] = [u, v, w] represents a direct edge from node u to v having w edge weight. You are also given a source vertex src.Compute the shortest distances from the src to all other vertices. If a vertex is unreachable from the src, its distance should be marked as 10⁸. Additionally, if the graph contains a negative weight cycle, return [-1] to indicate that shortest paths cannot be reliably computed.Examples:Input: V = 5, edges[][] = [[1, 3, 2], [4, 3, -1], [2, 4, 1], [1, 2, 1], [0, 1, 5]], src = 0

#### Examples

##### Example 1

- **Output:**
```text
[0, 5, 6, 6, 7]
```
- **Explanation:** Shortest Paths:For 0 to 1 minimum distance will be 5. By following path 0 - > 1 For 0 to 2 minimum distance will be 6. By following path 0 - > 1 - > 2 For 0 to 3 minimum distance will be 6. By following path 0 - > 1 - > 2 - > 4 - > 3 For 0 to 4 minimum distance will be 7. By following path 0 - > 1 - > 2 - > 4

##### Example 2

- **Input:**
```text
V = 4, edges[][] = [[0, 1, 4], [1, 2, -6], [2, 3, 5], [3, 1, -2]], src = 0
```
- **Output:**
```text
[-1]
```
- **Explanation:** The graph contains a negative weight cycle formed by the path 1 - > 2 - > 3 - > 1, where the total weight of the cycle is negative.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(V * E)
- **Expected Auxiliary Space Complexity:** O(V)

### Accepted Solutions (3)

#### Solution 1 (Java)

- **Submitted:** 2026-12-04 00:41:11
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {

        int INF = (int) 1e8;

        int[] dist = new int[V];

        // V = 5
        // INF = 100000000
        // Initially:
        // dist = [INF, INF, INF, INF, INF]

        Arrays.fill(dist, INF);

        // Ab sabhi nodes ki distance INF ho gayi:
        // dist = [INF, INF, INF, INF, INF]

        dist[src] = 0;

        // src = 0
        // Source node ki distance 0 hogi:
        // dist = [0, INF, INF, INF, INF]

        // Bellman-Ford mein V - 1 = 4 iterations hongi.
        // Har iteration mein saari edges check hongi.

        for (int i = 1; i < V; i++) {

            // ITERATION 1 se 4 tak chalega.
            // Har iteration mein edges ko ek-ek karke check karenge.

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                // Example edge = [1, 3, 2]
                // u = 1, v = 3, wt = 2
                //
                // Check:
                // dist[u] != INF
                // Aur dist[u] + wt < dist[v]
                //
                // Agar dono conditions true:
                // dist[v] = dist[u] + wt

                if (dist[u] != INF && dist[u] + wt < dist[v]) {

                    dist[v] = dist[u] + wt;

                    // Distance update hogi.
                    // Agar condition false hui, koi update nahi hoga.
                }
            }

            
            // dist = [0, 5, INF, INF, INF]
            
            
            // dist = [0, 5, 6, 7, INF]
            // dist = [0, 5, 6, 7, 7]
        
            // dist = [0, 5, 6, 6, 7]
        }

        // Ab negative-weight cycle check karenge.
        // Ek extra pass mein saari edges check hongi.
        // Agar koi distance aur kam ho sakti hai,
        // toh reachable negative-weight cycle present hai.

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF && dist[u] + wt < dist[v]) {

                // Negative cycle detect hui.
                // GFG ke is question mein [-1] return karna hai.
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Negative cycle nahi mili.
        // dist array ko ArrayList mein convert karenge.

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(dist[i]);
            //. ab ans return k liye dekha jae
            // i = 0 -> ans = [0]
            // i = 1 -> ans = [0, 5]
            // i = 2 -> ans = [0, 5, 6]
            // i = 3 -> ans = [0, 5, 6, 6]
            // i = 4 -> ans = [0, 5, 6, 6, 7]
        }

        return ans;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-04 00:40:19
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {

        int INF = (int) 1e8;

        int[] dist = new int[V];

        // V = 5
        // INF = 100000000
        // Initially:
        // dist = [INF, INF, INF, INF, INF]

        Arrays.fill(dist, INF);

        // Ab sabhi nodes ki distance INF ho gayi:
        // dist = [INF, INF, INF, INF, INF]

        dist[src] = 0;

        // src = 0
        // Source node ki distance 0 hogi:
        // dist = [0, INF, INF, INF, INF]

        // Bellman-Ford mein V - 1 = 4 iterations hongi.
        // Har iteration mein saari edges check hongi.

        for (int i = 1; i < V; i++) {

            // ITERATION 1 se 4 tak chalega.
            // Har iteration mein edges ko ek-ek karke check karenge.

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                // Example edge = [1, 3, 2]
                // u = 1, v = 3, wt = 2
                //
                // Check:
                // dist[u] != INF
                // Aur dist[u] + wt < dist[v]
                //
                // Agar dono conditions true:
                // dist[v] = dist[u] + wt

                if (dist[u] != INF && dist[u] + wt < dist[v]) {

                    dist[v] = dist[u] + wt;

                    // Distance update hogi.
                    // Agar condition false hui, koi update nahi hoga.
                }
            }

            // ITERATION 1 ke baad:
            // dist = [0, 5, INF, INF, INF]
            //
            // ITERATION 2 ke baad:
            // dist = [0, 5, 6, 7, INF]
            //
            // ITERATION 3 ke baad:
            // dist = [0, 5, 6, 7, 7]
            //
            // ITERATION 4 ke baad:
            // dist = [0, 5, 6, 6, 7]
        }

        // Ab negative-weight cycle check karenge.
        // Ek extra pass mein saari edges check hongi.
        // Agar koi distance aur kam ho sakti hai,
        // toh reachable negative-weight cycle present hai.

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF && dist[u] + wt < dist[v]) {

                // Negative cycle detect hui.
                // GFG ke is question mein [-1] return karna hai.
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Negative cycle nahi mili.
        // dist array ko ArrayList mein convert karenge.

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(dist[i]);

            // i = 0 -> ans = [0]
            // i = 1 -> ans = [0, 5]
            // i = 2 -> ans = [0, 5, 6]
            // i = 3 -> ans = [0, 5, 6, 6]
            // i = 4 -> ans = [0, 5, 6, 6, 7]
        }

        return ans;
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-04 00:29:43
- **Status:** Correct
- **Marks:** 4

```java
class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {

        // V = total vertices
        // edges[i] = {u, v, wt}
        // src = source node

        int INF = (int) 1e8;

        int[] dist = new int[V];

        // Initially sabhi nodes ka distance INF
        Arrays.fill(dist, INF);

        // Source node ka distance 0
        dist[src] = 0;

        // Step 1: Sabhi edges ko V-1 baar relax karenge
        for (int i = 1; i < V; i++) {

            for (int[] edge : edges) {

                int u = edge[0];  // Starting node
                int v = edge[1];  // Destination node
                int wt = edge[2]; // Edge weight

                // Agar u reachable hai aur uske through
                // v ka distance kam ho raha hai
                if (dist[u] != INF &&
                    dist[u] + wt < dist[v]) {

                    dist[v] = dist[u] + wt;
                }
            }
        }

        // Step 2: Negative weight cycle check
        // Agar ek aur relaxation possible hai,
        // toh negative cycle exist karti hai
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF &&
                dist[u] + wt < dist[v]) {

                // GFG convention: negative cycle par {-1}
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Step 3: int[] distance ko ArrayList mein convert karenge
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            // Unreachable node ke liye INF hi rehne denge,
            // GFG is problem mein unreachable distance ko
            // 1e8 ke roop mein expect karta hai
            ans.add(dist[i]);
        }

        return ans;
    }
}
```

*Generated on: 4/12/2026, 12:45:07 am*