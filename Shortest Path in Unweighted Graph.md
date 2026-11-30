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
    // time & Space comp..
    // time --> O(v + e)
    // bcz hum hr nodes k neighb... check kr rhe h if jiske neighbour present n hue to vo inner for loop run nhi krega isliye (v + e ) --> (v + 2e) times iterations se instead of ve
    // space --> v-->O(v) array liya v size k
    
    // Another's TC Input : 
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
    // isme sbse pehle aapn hr ek nodes ko check kr rhe h
    // so time iska --> O(v)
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
        // then us node k neighbour's(Edges)dekhenge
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
