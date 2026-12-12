## 01. Kruskal's Algorithm

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/minimum-spanning-tree-kruskals-algorithm/1)

### Problem Description

**Task:** Given a weighted, undirected, and connected graph with V vertices and edges are represented as an edge list edges[][], where edges[i] = [u, v, w] denotes an undirected edge between u and v with weight w. Find the sum of the weights of the edges in the Minimum Spanning Tree (MST) of the graph using Kruskal's Algorithm.Input: V = 3, edges[][] = [[0, 1, 5], [1, 2, 3], [0, 2, 1]]

#### Examples

##### Example 1

- **Output:**
```text
4 The Spanning Tree resulting in a weight of 4 is shown above.Input: V = 2, edges = [[0, 1, 5]] Output: 5 Explanation: Only one Spanning Tree is possible which has a weight of 5.
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(E * log(E))
- **Expected Auxiliary Space Complexity:** O(V + E)

### Accepted Solutions (4)

#### Solution 1 (Java)

- **Submitted:** 2026-12-13 01:40:52
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    
    static int find(int[] parent, int d){
        //
        // if vo khd k parent khd h so return that node
        if(parent[d] == d) return d;
        
        // if nhi h so means edge reject krni h bcz cycle form ho rhi
        return parent[d] = find(parent, parent[d]);
    }
    
    
    static int kruskalsMST(int V, int[][] edges) {
        /*
        working we need to connect nodes in such a way that is
        for connecting nodes in min cost
        so for that we sort the edges acc to weights in increasing order
        then we get u, src 
        v,dest 
        wt, weight
        
        connect u-->v with wgt
        
        then take next edge 
        then u
        v
        wt
        u-->v
        
        if(edge_count == v-1) break--> return min cost
        
        again next edge... till check cycle is not there
        next iteration u get
        u,
        v,
        wt
        
        if u & v have belong to same grp means same grps
        that means if we connect both of them we form a cycle
        
        so we reject that edge --> by checking their parent
        */
        
        // pehle sort krenge edges ko
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
        
        int[] pr = new int[V];
        // initially sbka parent vo khd honge
        for(int i = 0; i < V; i++){
            pr[i] = i;
        }
        int count = 0;
        int cost = 0;
        
        for(int[] edge: edges){
            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];
            
            // now check u,v, abt their parents
            int pu = find(pr, u);
            int pv = find(pr, v);
            
            // when they have diff parents
            if(pu != pv){
                pr[pu] = pv;
                count++;
                cost += wt;
            }
            
            
            // agar vo dono same root, grp ko belong kiye tb leave means
            // cycle form ho rha & we are at last v-1 edges we get
            if(count == V-1) break;
        }
        return cost;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-12 23:51:07
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

    class Solution {

             // BLOCK 1: Kisi node ka ultimate parent (root) find karta hai
             static int find(int[] parent, int x) {

                 // Agar node khud apna parent hai, toh wahi root hai
                 if (parent[x] == x) {
                     return x;
                 }

                 // Root milne ke baad direct root se connect kar do
                 return parent[x] = find(parent, parent[x]);
             }

             // BLOCK 2: Kruskal's Algorithm
static int kruskalsMST(int V, int[][] edges) {

                 // BLOCK 3: Saari edges ko increasing weight mein sort karo
                 Arrays.sort(edges, (a, b) -> a[2] - b[2]);

                 // BLOCK 4: Har node initially apna khud ka parent hai
                 int[] parent = new int[V];

                 for (int i = 0; i < V; i++) {
                     parent[i] = i;
                 }

                 // BLOCK 5: MST ka total cost aur selected edges count
                 int cost = 0;
                 int count = 0;

                 // BLOCK 6: Edges ko cheapest se expensive tak check karo
                 for (int[] edge : edges) {

                     int u = edge[0];
                     int v = edge[1];
                     int wt = edge[2];

                     // Dono nodes ke roots find karo
                     int pu = find(parent, u);
                     int pv = find(parent, v);

                     // Alag roots hain, toh edge select kar sakte hain
                     if (pu != pv) {
                         parent[pu] = pv;
                         cost += wt;
                         count++;
                     }

                     // V nodes ke MST mein V-1 edges hoti hain
                     if (count == V - 1) {
                         break;
                     }
                 }

                 return cost;
             }
         }
```

#### Solution 3 (Java)

- **Submitted:** 2026-11-27 00:30:18
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {

    static int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    static int kruskalsMST(int V, int[][] edges) {

        // Step 1: Sort edges by weight
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        // Input edges:
        // [0,1,5], [1,2,3], [0,2,1]
        //
        // Sorted edges:
        // [0,2,1], [1,2,3], [0,1,5]

        int[] parent = new int[V];
        int[] rank = new int[V];

        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        // Initially:
        // parent = [0,1,2]
        // rank   = [0,0,0]

        int totalCost = 0;
        int edgesUsed = 0;

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            if (rootU == rootV) {
                continue;
            }

            // Union by Rank
            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }

            totalCost += wt;
            edgesUsed++;

            // ========== DRY RUN ==========
            //
            // EDGE [0,2,1]:
            // rootU = 0, rootV = 2
            // Roots different -> SELECT
            // parent = [0,0,2]
            // rank   = [1,0,0]
            // totalCost = 1
            // edgesUsed = 1
            //
            // EDGE [1,2,3]:
            // rootU = 1, rootV = 0
            // Roots different -> SELECT
            // parent = [0,0,0]
            // rank   = [1,0,0]
            // totalCost = 4
            // edgesUsed = 2
            //
            // V - 1 = 3 - 1 = 2
            // MST complete -> BREAK
            //
            // Edge [0,1,5] is not processed.
            // ==============================

            if (edgesUsed == V - 1) {
                break;
            }
        }

        return edgesUsed == V - 1 ? totalCost : -1;
    }
}

/*
OUTPUT: 4

Selected edges:
(0,2) -> 1
(1,2) -> 3

Total MST cost = 1 + 3 = 4

Time Complexity: O(E log E)
Auxiliary Space: O(V)
*/
```

#### Solution 4 (Java)

- **Submitted:** 2026-11-26 23:25:07
- **Status:** Correct
- **Marks:** 4

```java
import java.util.*;

class Solution {

    // DSU: Find the ultimate parent of a vertex
    static int find(int[] parent, int x) {

        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }

        return parent[x];
    }

    static int kruskalsMST(int V, int[][] edges) {

        // STEP 1: Sort all edges by weight in ascending order
        Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

        // DRY RUN:
        // Original edges:
        // [0,1,10], [0,2,6], [0,3,5],
        // [1,3,15], [2,3,4]
        //
        // Sorted edges:
        // [2,3,4], [0,3,5], [0,2,6],
        // [0,1,10], [1,3,15]

        int[] parent = new int[V];
        int[] rank = new int[V];

        for (int i = 0; i < V; i++) {
            parent[i] = i;
        }

        // Initially:
        // parent = [0, 1, 2, 3]
        // rank   = [0, 0, 0, 0]
        //
        // Har vertex apne separate set mein hai.

        int totalCost = 0;
        int edgesUsed = 0;

        // STEP 2: Process edges in sorted order
        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int wt = edge[2];

            int rootU = find(parent, u);
            int rootV = find(parent, v);

            // Same root means cycle will form
            if (rootU == rootV) {
                continue;
            }

            // STEP 3: Union by Rank
            if (rank[rootU] < rank[rootV]) {
                parent[rootU] = rootV;
            } 
            else if (rank[rootU] > rank[rootV]) {
                parent[rootV] = rootU;
            } 
            else {
                parent[rootV] = rootU;
                rank[rootU]++;
            }

            totalCost += wt;
            edgesUsed++;

            // ================= DRY RUN =================
            //
            // EDGE 1: [2,3,4]
            // rootU = 2, rootV = 3
            // Different roots -> SELECT
            // parent = [0,1,2,2]
            // rank   = [0,0,1,0]
            // totalCost = 4, edgesUsed = 1
            //
            // EDGE 2: [0,3,5]
            // find(0) = 0, find(3) = 2
            // Different roots -> SELECT
            // parent = [2,1,2,2]
            // rank   = [0,0,1,0]
            // totalCost = 9, edgesUsed = 2
            //
            // EDGE 3: [0,2,6]
            // find(0) = 2, find(2) = 2
            // Same root -> SKIP (cycle)
            // totalCost = 9, edgesUsed = 2
            //
            // EDGE 4: [0,1,10]
            // find(0) = 2, find(1) = 1
            // Different roots -> SELECT
            // parent[1] = 2
            // totalCost = 19, edgesUsed = 3
            //
            // V - 1 = 4 - 1 = 3 edges
            // MST complete -> BREAK
            // ==========================================

            if (edgesUsed == V - 1) {
                break;
            }
        }

        // Connected graph: return MST cost.
        // Disconnected graph: MST does not exist.
        return edgesUsed == V - 1 ? totalCost : -1;
    }
}

/*
TEST CASE:

V = 4
edges = {
    {0,1,10},
    {0,2,6},
    {0,3,5},
    {1,3,15},
    {2,3,4}
};

OUTPUT: 19

Selected edges:
(2,3) -> 4
(0,3) -> 5
(0,1) -> 10

Minimum Cost = 4 + 5 + 10 = 19

Time Complexity: O(E log E)
Auxiliary Space: O(V)
*/
```

*Generated on: 13/12/2026, 1:41:19 am*