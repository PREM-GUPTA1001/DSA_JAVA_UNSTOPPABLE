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
