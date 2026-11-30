## 01. Shortest Path in Unweighted Graph

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph-having-unit-distance/1)

### Problem Description

**Task:** Given an undirected graph with V vertices numbered from 0 to V-1 represented by an adjacency list adj[][], where adj[i] contains all vertices adjacent to vertex i, given two vertices src and dest, find the length of the shortest path from src to dest. If there is no path between src and dest, return -1.Note: All edges have a unit weight of 1.Examples :Input: adj[][] = [[1, 3], [0, 2], [1, 6], [0, 4], [3, 5], [4, 6], [2, 5, 7, 8], [6, 8], [6, 7]], src = 0, dest = 8

#### Examples

##### Example 1

- **Output:**
```text
-1
```
- **Explanation:** There is no path between vertices 3 and 2.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(V + E)
- **Expected Auxiliary Space Complexity:** O(V)

### Accepted Solutions (3)

#### Solution 1 (Java)

- **Submitted:** 2026-12-01 00:44:45
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
  public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src,
                          int dest) {   
    // shortest path in unweighted graph m
    // pehla algo hota h by BFS 
    int v = adj.size();
    //  pehle aapn array lenge adj.size ki usme by default 
    // -1 se fill krenge
    int[] distance = new int[v];
    Arrays.fill(distance, -1);
    // {-1, -1, -1, -1, -1, -1, -1, -1, -1}
    distance[src] = 0;
    
    // {0, -1, -1, -1, -1, -1, -1, -1, -1}
    Queue<Integer> q = new LinkedList<>();
    q.offer(src);
    
    
    // For Input : 
    //   [[3, 1, 2], [2, 0, 3], [1, 0], [0, 1]]
    //   2
    //   1
    //   Your Code's output is: 
    //   0
    //   It's Correct output is: 
    //   1
    //  0 
    /*
    0 
3-- 1 --2
// size = 4
// dist = {-1,-1,-1,-1}
// src = 2, dest = 1
// {-1,-1,0,-1}
    */
    while(!q.isEmpty()){
        
        // pehle aapn node nikalenge
        int node = q.poll(); // 0 
        // 1
        // 3
        // 2
        // 4
        // 6
        // 5
        // 7
        // 8
        if(node == dest) return distance[node];
        // then us node k neighbour's dekhenge
        for(int neighbour: adj.get(node)){
            // hume neighbour (1,3) mila
            // 1 tk ki distance k liye node(0) k distance + 1 krke neighbour (node) index m update krna
            // agar neighbour visited n hua tb hi aapn usme distance update kr skte h
            // node --> neighbour
            
            // 1 --> 2
            // 3 --> 4
            // 2 --> 6
            // 4 --> 5
            // 6 --> 7,8
            // 6 --> 7
            // 6 --> 8
            // 5--> 6 --> != -1 dist... 
            if(distance[neighbour] == -1){
                distance[neighbour] = distance[node] + 1;
            // {0, 1, 2, 1, 2, 3, 3, 4, 4}
            //  0   1  2  3  4  5 6  7,  8
            // dist[7] = dist[6] + 1
            // dist[7] = 4
            // dist[8] = 4
            q.offer(neighbour);
            }
            // 1,3
            // 3, 2
            // 2, 4 
            // 4, 6
            // 6, 5
            // 5, 7,8
            // 7, 8
            
        }
     // {0, 1, 2, 1, -1, -1, -1, -1, -1}
    
    // source --> 0 h so src tk ki distance pehle 0 select
    // 0 --> 1,3 --> -1 + 1 --> dist[1] = 0 + 1
    // dist[3] = 0 + 1
    // 
    // 
    // pehle aapn node 0 select kiye
    // then uske neighbour's (1,3) select
    // if pehle neighbour 1 aaya then to uske node tk
    // ki distance k sum (+ 1)
    //
    
    }
    return -1;
    
  }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-01 00:26:29
- **Status:** Correct
- **Marks:** 0

```java
import java.util.*;

class Solution {
  public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src,
                          int dest) {   
    // shortest path in unweighted graph m
    // pehla algo hota h by BFS 
    int v = adj.size();
    //  pehle aapn array lenge adj.size ki usme by default 
    // -1 se fill krenge
    int[] distance = new int[v];
    Arrays.fill(distance, -1);
    // {-1, -1, -1, -1, -1, -1, -1, -1, -1}
    distance[src] = 0;
    
    // {0, -1, -1, -1, -1, -1, -1, -1, -1}
    Queue<Integer> q = new LinkedList<>();
    q.offer(src);
    
    
    // For Input : 
    //   [[3, 1, 2], [2, 0, 3], [1, 0], [0, 1]]
    //   2
    //   1
    //   Your Code's output is: 
    //   0
    //   It's Correct output is: 
    //   1
    //  0 
    /*
    0 
3-- 1 --2
// size = 4
// dist = {-1,-1,-1,-1}
// src = 2, dest = 1
// {-1,-1,0,-1}
    */
    while(!q.isEmpty()){
        
        // pehle aapn node nikalenge
        int node = q.poll(); // 0 
        // 1
        // 3
        // 2
        // 4
        // 6
        // 5
        // 7
        // 8
        
        if(node == dest) return distance[node];
        // then us node k neighbour's dekhenge
        for(int neighbour: adj.get(node)){
            // hume neighbour (1,3) mila
            // 1 tk ki distance k liye node(0) k distance + 1 krke neighbour (node) index m update krna
            // agar neighbour visited n hua tb hi aapn usme distance update kr skte h
            // node --> neighbour
            
            // 1 --> 2
            // 3 --> 4
            // 2 --> 6
            // 4 --> 5
            // 6 --> 7, 8 --> 7
            // 6 --> 8
            // 7 --> X
            // 8 --> X.
            // 6 --> 7,8
            if(distance[neighbour] == -1){
                distance[neighbour] = distance[node] + 1;
            // {0, 1, 2, 1, 2, 3, 3, 4, 4}
            
            q.offer(neighbour);
            }
            
            // 1, 3 
            // 3, 2 
            // 2, 4
            // 4, 6
            // 6, 5
            // 5, 7,
            // 5,7,8
            // 7,8,6 
            // 8, 6
            // 6
            
        }
     // {0, 1, 2, 1, -1, -1, -1, -1, -1}
    
    // source --> 0 h so src tk ki distance pehle 0 select
    // 0 --> 1,3 --> -1 + 1 --> dist[1] = 0 + 1
    // dist[3] = 0 + 1
    // 
    // 
    // pehle aapn node 0 select kiye
    // then uske neighbour's (1,3) select
    // if pehle neighbour 1 aaya then to uske node tk
    // ki distance k sum (+ 1)
    //
    
    }
    return -1;
    
  }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-11-30 01:17:25
- **Status:** Correct
- **Marks:** 4

```java
import java.util.*;

class Solution {
    public int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest) {

        int V = adj.size(); // V = 9 (vertices 0 to 8)

        int[] dist = new int[V];
        Arrays.fill(dist, -1);

        // Initially:
        // dist = [-1, -1, -1, -1, -1, -1, -1, -1, -1]

        Queue<Integer> q = new LinkedList<>();

        q.offer(src);  // q = [0]
        dist[src] = 0;

        // dist = [0, -1, -1, -1, -1, -1, -1, -1, -1]

        while (!q.isEmpty()) {

            int node = q.poll();

            // DRY RUN:
            //
            // 1) node = 0
            //    Neighbours = [1, 3]
            //    dist[1] = dist[0] + 1 = 1
            //    dist[3] = dist[0] + 1 = 1
            //    q = [1, 3]
            //    dist = [0, 1, -1, 1, -1, -1, -1, -1, -1]
            //
            // 2) node = 1
            //    Neighbours = [0, 2]
            //    0 already visited; dist[2] = 2
            //    q = [3, 2]
            //    dist = [0, 1, 2, 1, -1, -1, -1, -1, -1]
            //
            // 3) node = 3
            //    Neighbours = [0, 4]
            //    0 already visited; dist[4] = 2
            //    q = [2, 4]
            //    dist = [0, 1, 2, 1, 2, -1, -1, -1, -1]
            //
            // 4) node = 2
            //    Neighbours = [1, 6]
            //    1 already visited; dist[6] = 3
            //    q = [4, 6]
            //    dist = [0, 1, 2, 1, 2, -1, 3, -1, -1]
            //
            // 5) node = 4
            //    Neighbours = [3, 5]
            //    3 already visited; dist[5] = 3
            //    q = [6, 5]
            //    dist = [0, 1, 2, 1, 2, 3, 3, -1, -1]
            //
            // 6) node = 6
            //    Neighbours = [2, 5, 7, 8]
            //    2 and 5 already visited
            //    dist[7] = 4
            //    dist[8] = 4
            //    q = [5, 7, 8]
            //    dist = [0, 1, 2, 1, 2, 3, 3, 4, 4]
            //
            // 7) node = 5
            //    Neighbours = [4, 6]
            //    Both already visited
            //    q = [7, 8]
            //
            // 8) node = 7
            //    Neighbours = [6, 8]
            //    Both already visited
            //    q = [8]
            //
            // 9) node = 8
            //    node == dest (8)
            //    Return dist[8] = 4

            if (node == dest) {
                return dist[node];
            }

            for (int neighbour : adj.get(node)) {

                if (dist[neighbour] == -1) {
                    dist[neighbour] = dist[node] + 1;
                    q.offer(neighbour);
                }
            }
        }

        return -1; // Destination unreachable

        // TIME COMPLEXITY: O(V + E)
        // Each vertex and edge is processed at most a constant number of times.
        //
        // AUXILIARY SPACE: O(V)
        // dist[] = O(V), queue = O(V)
    }
}
```

*Generated on: 1/12/2026, 12:45:19 am*