## 01. Bellman Ford

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/distance-from-the-source-bellman-ford-algorithm/1)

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

### Accepted Solutions (5)

#### Solution 1 (Java)

- **Submitted:** 2026-12-13 13:18:06
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {
/*
working:-- 
    
sbse pehle src vertex ki distance 0 krenge 
then 
edges m find krenge ki src vertex mile src to dest.. such type

iske liye v-1 iterations lgaenge 
hr baar edges m src y current vertex check krenge ki 
actually m aapn k src vertex whi h 

when we found src vertex check it's distance != infinity
 && src_wgt + their dest_wgt < dest_actual_wht
 then update their dest_act_wgt
 
then in next iteration search edges 
srch abt src vertex(curr node) then 
curr_src_wgt + dest_wgt < dest_ac_wgt 
then update their dest_act_wgt
 
& for -ve wgt cycle detection at last we check one more time
edges
then in next iteration search edges 
srch abt src vertex(curr node) then 
curr_src_wgt + dest_wgt < dest_ac_wgt 
then update their dest_act_wgt

that mean's distance also update this time this means
-ve edge cycle is also exist there so return -1


















*/
        int INF = (int) 1e8;
        // INF = 100000000, matlab abhi distance pata nahi hai.

        int[] dist = new int[V];
        Arrays.fill(dist, INF);

        // V = 5, nodes = 0, 1, 2, 3, 4
        // Initially dist = [INF, INF, INF, INF, INF]

        dist[src] = 0;

        // src = 0
        // dist = [0, INF, INF, INF, INF]


        // Bellman-Ford mein V - 1 = 4 iterations bcz shortest path m cycle nhi h so v-1 edges ho skti h 
        for (int i = 1; i < V; i++) {

            /*
            ==========================================
            ITERATION 1 (i = 1)
            Starting dist = [0, INF, INF, INF, INF]

            Edge [1, 3, 2]
            dist[1] = INF, matlab node 1 abhi reachable nahi.
            Isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [4, 3, -1]
            dist[4] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [2, 4, 1]
            dist[2] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [1, 2, 1]
            dist[1] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [0, 1, 5]
            dist[0] = 0, dist[1] = INF
            0 + 5 < INF, TRUE
            dist[1] = 0 + 5 = 5
            dist = [0, 5, INF, INF, INF]

            END ITERATION 1
            dist = [0, 5, INF, INF, INF]
            ==========================================
            */


            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                // Edge [u, v, wt]
                // u = starting node, v = destination, wt = weight

                if (dist[u] != INF && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }

                /*
                ==========================================
                ITERATION 2 (i = 2)
                Starting dist = [0, 5, INF, INF, INF]

                Edge [1, 3, 2]
                dist[1] = 5, dist[3] = INF
                5 + 2 = 7 < INF
                dist[3] = 7
                dist = [0, 5, INF, 7, INF]

                Edge [4, 3, -1]
                dist[4] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [2, 4, 1]
                dist[2] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [1, 2, 1]
                dist[1] = 5, dist[2] = INF
                5 + 1 = 6 < INF
                dist[2] = 6
                dist = [0, 5, 6, 7, INF]

                Edge [0, 1, 5]
                dist[0] + 5 = 5
                dist[1] = 5
                5 < 5 is FALSE, no update.

                END ITERATION 2
                dist = [0, 5, 6, 7, INF]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 3 (i = 3)
                Starting dist = [0, 5, 6, 7, INF]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = INF, no update.

                Edge [2, 4, 1]
                dist[2] = 6, dist[4] = INF
                6 + 1 = 7 < INF
                dist[4] = 7
                dist = [0, 5, 6, 7, 7]

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                6 < 6 is FALSE, no update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 3
                dist = [0, 5, 6, 7, 7]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 4 (i = 4)
                Starting dist = [0, 5, 6, 7, 7]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = 7, dist[3] = 7
                7 + (-1) = 6 < 7
                TRUE, update dist[3] = 6
                dist = [0, 5, 6, 6, 7]

                Edge [2, 4, 1]
                6 + 1 = 7
                dist[4] = 7
                7 < 7 is FALSE, no update.

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                No update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 4
                dist = [0, 5, 6, 6, 7]
                ==========================================
                */
            }
        }


        // Negative-weight cycle detection.
        // Har edge ko ek baar aur check karenge.
        // Agar koi distance aur kam ho sakta hai,
        // toh reachable negative-weight cycle hai.
        
        /*
        NEGATIVE CYCLE DETECTION

        Ab edges ko ek extra baar check karenge.

        Edge [0, 1, 4]:

        dist[0] + 4 = 4
        4 < -5 is FALSE.


        Edge [1, 2, -6]:

        dist[1] = -5
        dist[2] = -8

        dist[1] + (-6) = -11

        Check:
        -11 < -8  ==> TRUE

        Matlab distance abhi bhi improve ho rahi hai!

        Isliye negative-weight cycle exist karti hai.

        return new ArrayList<>(Arrays.asList(-1));

        OUTPUT:
        [-1]
        */
    /*
    
    -ve cycle detection

    Ab edges ko ek extra baar check karenge.

    Edge [0, 1, 4]:

    dist[0] + 4 = 4
    4 < -5 is FALSE.


    Edge [1, 2, -6]:

    dist[1] = -5
    dist[2] = -8

    dist[1] + (-6) = -11

    -11 < -8  ==> TRUE

    Matlab distance abhi bhi improve ho rahi hai!

    Isliye negative-weight cycle exist karti hai.

    return new ArrayList<>(Arrays.asList(-1));
*/
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF && dist[u] + wt < dist[v]) {
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Koi negative-weight cycle nahi mila.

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

/*
INPUT:
V = 5

edges = [
    [1, 3, 2],
    [4, 3, -1],
    [2, 4, 1],
    [1, 2, 1],
    [0, 1, 5]
]

src = 0

OUTPUT:
[0, 5, 6, 6, 7]

TIME COMPLEXITY:
O(V * E) + O(E) + O(V)
= O(V * E)

SPACE COMPLEXITY:
O(V) for dist[] and ans.
*/
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-13 12:53:10
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {

        int INF = (int) 1e8;
        // INF = 100000000, matlab abhi distance pata nahi hai.

        int[] dist = new int[V];
        Arrays.fill(dist, INF);

        // V = 5, nodes = 0, 1, 2, 3, 4
        // Initially dist = [INF, INF, INF, INF, INF]

        dist[src] = 0;

        // src = 0
        // dist = [0, INF, INF, INF, INF]


        // Bellman-Ford mein V - 1 = 4 iterations chalengi.
        for (int i = 0; i < V; i++) {

            /*
            ==========================================
            ITERATION 1 (i = 1)
            Starting dist = [0, INF, INF, INF, INF]

            Edge [1, 3, 2]
            dist[1] = INF, matlab node 1 abhi reachable nahi.
            Isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [4, 3, -1]
            dist[4] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [2, 4, 1]
            dist[2] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [1, 2, 1]
            dist[1] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [0, 1, 5]
            dist[0] = 0, dist[1] = INF
            0 + 5 < INF, TRUE
            dist[1] = 0 + 5 = 5
            dist = [0, 5, INF, INF, INF]

            END ITERATION 1
            dist = [0, 5, INF, INF, INF]
            ==========================================
            */


            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                // Edge [u, v, wt]
                // u = starting node, v = destination, wt = weight

                if (dist[u] != INF && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }

                /*
                ==========================================
                ITERATION 2 (i = 2)
                Starting dist = [0, 5, INF, INF, INF]

                Edge [1, 3, 2]
                dist[1] = 5, dist[3] = INF
                5 + 2 = 7 < INF
                dist[3] = 7
                dist = [0, 5, INF, 7, INF]

                Edge [4, 3, -1]
                dist[4] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [2, 4, 1]
                dist[2] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [1, 2, 1]
                dist[1] = 5, dist[2] = INF
                5 + 1 = 6 < INF
                dist[2] = 6
                dist = [0, 5, 6, 7, INF]

                Edge [0, 1, 5]
                dist[0] + 5 = 5
                dist[1] = 5
                5 < 5 is FALSE, no update.

                END ITERATION 2
                dist = [0, 5, 6, 7, INF]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 3 (i = 3)
                Starting dist = [0, 5, 6, 7, INF]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = INF, no update.

                Edge [2, 4, 1]
                dist[2] = 6, dist[4] = INF
                6 + 1 = 7 < INF
                dist[4] = 7
                dist = [0, 5, 6, 7, 7]

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                6 < 6 is FALSE, no update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 3
                dist = [0, 5, 6, 7, 7]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 4 (i = 4)
                Starting dist = [0, 5, 6, 7, 7]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = 7, dist[3] = 7
                7 + (-1) = 6 < 7
                TRUE, update dist[3] = 6
                dist = [0, 5, 6, 6, 7]

                Edge [2, 4, 1]
                6 + 1 = 7
                dist[4] = 7
                7 < 7 is FALSE, no update.

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                No update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 4
                dist = [0, 5, 6, 6, 7]
                ==========================================
                */
            }
        }


        // Negative-weight cycle detection.
        // Har edge ko ek baar aur check karenge.
        // Agar koi distance aur kam ho sakta hai,
        // toh reachable negative-weight cycle hai.

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF && dist[u] + wt < dist[v]) {
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Koi negative-weight cycle nahi mila.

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

/*
INPUT:
V = 5

edges = [
    [1, 3, 2],
    [4, 3, -1],
    [2, 4, 1],
    [1, 2, 1],
    [0, 1, 5]
]

src = 0

OUTPUT:
[0, 5, 6, 6, 7]

TIME COMPLEXITY:
O(V * E) + O(E) + O(V)
= O(V * E)

SPACE COMPLEXITY:
O(V) for dist[] and ans.
*/
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-13 12:32:32
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
    public ArrayList<Integer> bellmanFord(int V, int[][] edges, int src) {

        int INF = (int) 1e8;
        // INF = 100000000, matlab abhi distance pata nahi hai.

        int[] dist = new int[V];
        Arrays.fill(dist, INF);

        // V = 5, nodes = 0, 1, 2, 3, 4
        // Initially dist = [INF, INF, INF, INF, INF]

        dist[src] = 0;

        // src = 0
        // dist = [0, INF, INF, INF, INF]


        // Bellman-Ford mein V - 1 = 4 iterations chalengi.
        for (int i = 1; i < V; i++) {

            /*
            ==========================================
            ITERATION 1 (i = 1)
            Starting dist = [0, INF, INF, INF, INF]

            Edge [1, 3, 2]
            dist[1] = INF, matlab node 1 abhi reachable nahi.
            Isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [4, 3, -1]
            dist[4] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [2, 4, 1]
            dist[2] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [1, 2, 1]
            dist[1] = INF, isliye update nahi hoga.
            dist = [0, INF, INF, INF, INF]

            Edge [0, 1, 5]
            dist[0] = 0, dist[1] = INF
            0 + 5 < INF, TRUE
            dist[1] = 0 + 5 = 5
            dist = [0, 5, INF, INF, INF]

            END ITERATION 1
            dist = [0, 5, INF, INF, INF]
            ==========================================
            */


            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                // Edge [u, v, wt]
                // u = starting node, v = destination, wt = weight

                if (dist[u] != INF && dist[u] + wt < dist[v]) {
                    dist[v] = dist[u] + wt;
                }

                /*
                ==========================================
                ITERATION 2 (i = 2)
                Starting dist = [0, 5, INF, INF, INF]

                Edge [1, 3, 2]
                dist[1] = 5, dist[3] = INF
                5 + 2 = 7 < INF
                dist[3] = 7
                dist = [0, 5, INF, 7, INF]

                Edge [4, 3, -1]
                dist[4] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [2, 4, 1]
                dist[2] = INF, no update.
                dist = [0, 5, INF, 7, INF]

                Edge [1, 2, 1]
                dist[1] = 5, dist[2] = INF
                5 + 1 = 6 < INF
                dist[2] = 6
                dist = [0, 5, 6, 7, INF]

                Edge [0, 1, 5]
                dist[0] + 5 = 5
                dist[1] = 5
                5 < 5 is FALSE, no update.

                END ITERATION 2
                dist = [0, 5, 6, 7, INF]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 3 (i = 3)
                Starting dist = [0, 5, 6, 7, INF]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = INF, no update.

                Edge [2, 4, 1]
                dist[2] = 6, dist[4] = INF
                6 + 1 = 7 < INF
                dist[4] = 7
                dist = [0, 5, 6, 7, 7]

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                6 < 6 is FALSE, no update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 3
                dist = [0, 5, 6, 7, 7]
                ==========================================
                */


                /*
                ==========================================
                ITERATION 4 (i = 4)
                Starting dist = [0, 5, 6, 7, 7]

                Edge [1, 3, 2]
                5 + 2 = 7
                dist[3] = 7
                7 < 7 is FALSE, no update.

                Edge [4, 3, -1]
                dist[4] = 7, dist[3] = 7
                7 + (-1) = 6 < 7
                TRUE, update dist[3] = 6
                dist = [0, 5, 6, 6, 7]

                Edge [2, 4, 1]
                6 + 1 = 7
                dist[4] = 7
                7 < 7 is FALSE, no update.

                Edge [1, 2, 1]
                5 + 1 = 6
                dist[2] = 6
                No update.

                Edge [0, 1, 5]
                0 + 5 = 5
                dist[1] = 5
                No update.

                END ITERATION 4
                dist = [0, 5, 6, 6, 7]
                ==========================================
                */
            }
        }


        // Negative-weight cycle detection.
        // Har edge ko ek baar aur check karenge.
        // Agar koi distance aur kam ho sakta hai,
        // toh reachable negative-weight cycle hai.
        
        /*
        NEGATIVE CYCLE DETECTION

        Ab edges ko ek extra baar check karenge.

        Edge [0, 1, 4]:

        dist[0] + 4 = 4
        4 < -5 is FALSE.


        Edge [1, 2, -6]:

        dist[1] = -5
        dist[2] = -8

        dist[1] + (-6) = -11

        Check:
        -11 < -8  ==> TRUE

        Matlab distance abhi bhi improve ho rahi hai!

        Isliye negative-weight cycle exist karti hai.

        return new ArrayList<>(Arrays.asList(-1));

        OUTPUT:
        [-1]
        */

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            if (dist[u] != INF && dist[u] + wt < dist[v]) {
                return new ArrayList<>(Arrays.asList(-1));
            }
        }

        // Koi negative-weight cycle nahi mila.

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

/*
INPUT:
V = 5

edges = [
    [1, 3, 2],
    [4, 3, -1],
    [2, 4, 1],
    [1, 2, 1],
    [0, 1, 5]
]

src = 0

OUTPUT:
[0, 5, 6, 6, 7]

TIME COMPLEXITY:
O(V * E) + O(E) + O(V)
= O(V * E)

SPACE COMPLEXITY:
O(V) for dist[] and ans.
*/
```

#### Solution 4 (Java)

- **Submitted:** 2026-12-05 21:14:43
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

#### Solution 5 (Java)

- **Submitted:** 2026-12-05 21:14:37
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

*Generated on: 13/12/2026, 1:19:31 pm*