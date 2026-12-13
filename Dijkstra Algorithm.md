## 01. Dijkstra Algorithm

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/implementing-dijkstra-set-1-adjacency-matrix/1)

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

### Accepted Solutions (5)

#### Solution 1 (Java)

- **Submitted:** 2026-12-13 11:05:56
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
// Input: adj[][][] = [[[1, 1], [2, 6]], [[0, 1], [2, 3]], [[0, 6], [1, 3]]], src = 2
// Output: [4, 3, 0]
/*
working --> start from src vertex 
// wht till src vertex -->0(src k  src k wgt 0 hoga)
//check neighbour
// 0,6 & 1,3
// distance till 0th vertex --> srcwgt + neigh_k_wht 
// cal_dist < initial_distance 
// update distance 
// go for that node --> add in pq


// we have path 2--1 with wht -3
// curr vertex --> 1
// wgt till curr vertex --> 3
// check neighbour reaching distance
// dis till 1st vertex --> currwht + neigh_k_wht
// cal_distance < initial_distance of that vertex
// update distance 
// go for that node --> add in pq

//


*/    
    // Dijkstra algorithm:-- we have vertices, & non-negative
    // edges we need to calculate the shortest distance 
    // from src vertex to every vertex in the graph(nodes + edges)
    
    // firstly we take a priority queue for that one that represent the min weight's that should be come to first
    PriorityQueue<int []>pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
    // that represent the edge, weight
    
    pq.offer(new int[]{src, 0});
    
    int v = adj.size(); // vertex
    // array for return the distance from src vertex itself to other's
    int[] distance = new int[v];
    // dis-->[0 , 0 , 0]
    
    // we need to calculate shortest distance so we initialise it with max value of int
    Arrays.fill(distance, Integer.MAX_VALUE);
    
    // distance from src to itself is 0
    distance[src] = 0;
    
    // distance --> [INF, INF, 0];
    
    // now we need to calculate distance --> for that we need to circulate the graph
    
    while(!pq.isEmpty()){
        // take the edge with vertex , wgt
        int[] node = pq.poll();
        // node --> 2, 0
        
        int vertex = node[0]; // 2
        int weight = node[1]; // 0
        
        if(weight != distance[vertex]){
            continue;
        }
        /*
        
        pq.poll() se {0, 6} niklega.

        vertex = 0
        weight = 6

        Ab check karo:

        if (weight != distance[vertex])

        6 != distance[0]
        6 != 4 -> true

        continue execute hoga.

        Matlab ye purani entry hai.
        Vertex 0 ki better distance 4 pehle hi mil chuki hai.
        Isliye is entry ke neighbours dobara check nahi karenge.
        */
        // now check their respective neighbours for shortest path
        for(ArrayList<Integer> edge: adj.get(vertex)){
            // edge --> 0, 6
            int neighbour = edge.get(0);
            int neigh_k_wgt = edge.get(1);
            // next node tk k distance k liye current node tk ki distance + next node jha jaa rhe uska weigh from src vertex itself
            int total_distance = weight + neigh_k_wgt;
            // now check that distance is shorter or not
            if(total_distance < distance[neighbour]){
                distance[neighbour] = total_distance;
                pq.offer(new int[]{neighbour, total_distance});
            }
        }
    }
    // ab array se nikal rhe h elements arraylst m insert krenge
    ArrayList<Integer> ans = new ArrayList<>();
    for(int d: distance ){
        ans.add(d);
    }
    return ans;
    }
}
```
