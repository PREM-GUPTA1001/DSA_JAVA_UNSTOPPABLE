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

#### Solution 2 (Java)

- **Submitted:** 2026-12-13 10:53:01
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
// Input: adj[][][] = [[[1, 1], [2, 6]], [[0, 1], [2, 3]], [[0, 6], [1, 3]]], src = 2
// Output: [4, 3, 0]
/**/    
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

#### Solution 3 (Java)

- **Submitted:** 2026-12-03 02:06:10
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {
// Input: adj[][][] = [[[1, 1], [2, 6]], [[0, 1], [2, 3]], [[0, 6], [1, 3]]], src = 2
// Output: [4, 3, 0]
    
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

#### Solution 4 (Java)

- **Submitted:** 2026-12-01 23:20:33
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {

        int V = adj.size();
        // V = 3

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        // dist = [INF, INF, INF]

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        // Queue mein {vertex, distance} store hoga
        // Distance ke basis par minimum entry pehle niklegi

        dist[src] = 0;
        // src = 2
        // dist = [INF, INF, 0]

        pq.offer(new int[]{src, 0});
        // pq = [{2, 0}]

        // -----------------------------------------
        // ITERATION 1: Vertex 2 process hoga
        // -----------------------------------------

        // pq.poll() -> {2, 0}
        // node = 2, distance = 0

        // Vertex 2 ke neighbours: 0 and 1

        // Neighbour 0:
        // weight = 6
        // newDist = 0 + 6 = 6
        // 6 < dist[0] (INF) -> true
        // dist[0] = 6
        // pq.offer({0, 6})

        // Neighbour 1:
        // weight = 3
        // newDist = 0 + 3 = 3
        // 3 < dist[1] (INF) -> true
        // dist[1] = 3
        // pq.offer({1, 3})

        // Ab:
        // dist = [6, 3, 0]
        // pq = [{1, 3}, {0, 6}]
        // {1, 3} pehle niklega kyunki distance 3 < 6

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            // Minimum distance wali entry niklegi

            int node = curr[0];
            // Current vertex

            int distance = curr[1];
            // Source se current vertex tak distance

            if (distance != dist[node]) {
                continue;
            }
            // Agar queue mein purani distance wali entry hai,
            // toh us vertex ko dobara process nahi karenge

            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbour = edge.get(0);
                int weight = edge.get(1);

                int newDist = distance + weight;

                if (newDist < dist[neighbour]) {

                    dist[neighbour] = newDist;
                    pq.offer(new int[]{neighbour, newDist});
                }
            }

            // =========================================
            // ITERATION 2: Vertex 1 process hoga
            // =========================================

            // pq.poll() -> {1, 3}
            // node = 1, distance = 3

            // Neighbour 0:
            // weight = 1
            // newDist = 3 + 1 = 4
            // 4 < dist[0] (6) -> true
            // dist[0] = 4
            // pq.offer({0, 4})

            // Neighbour 2:
            // weight = 3
            // newDist = 3 + 3 = 6
            // 6 < dist[2] (0) -> false
            // dist[2] mein koi change nahi hoga

            // Ab:
            // dist = [4, 3, 0]
            // pq = [{0, 4}, {0, 6}]
            //
            // IMPORTANT:
            // Vertex 0 tak pehle distance 6 mila tha,
            // lekin ab ek chhota distance 4 mil gaya.
            // Isliye dist[0] update ho gaya.

            // =========================================
            // ITERATION 3: Vertex 0, distance 4
            // =========================================

            // pq.poll() -> {0, 4}
            // node = 0, distance = 4

            // Neighbour 1:
            // weight = 1
            // newDist = 4 + 1 = 5
            // 5 < dist[1] (3) -> false
            // Update nahi hoga

            // Neighbour 2:
            // weight = 6
            // newDist = 4 + 6 = 10
            // 10 < dist[2] (0) -> false
            // Update nahi hoga

            // Ab:
            // dist = [4, 3, 0]
            // pq = [{0, 6}]

            // =========================================
            // ITERATION 4: Purani entry {0, 6}
            // =========================================

            // pq.poll() -> {0, 6}
            // node = 0, distance = 6

            // Lekin dist[0] = 4 hai.
            // Queue ki entry {0, 6} purani ho chuki hai.

            // if (distance != dist[node])
            // if (6 != 4) -> true
            // continue execute hoga.
            // Vertex 0 ke neighbours dobara check nahi honge.

            // Ab pq empty hai, while loop stop ho jayega.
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

#### Solution 5 (Java)

- **Submitted:** 2026-12-01 22:51:01
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public ArrayList<Integer> dijkstra(
        ArrayList<ArrayList<ArrayList<Integer>>> adj, int src) {

        int V = adj.size();
        // V = 3

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        // dist = [INF, INF, INF]

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        // Queue mein {vertex, distance} store hoga
        // Distance ke basis par minimum entry pehle niklegi

        dist[src] = 0;
        // src = 2
        // dist = [INF, INF, 0]

        pq.offer(new int[]{src, 0});
        // pq = [{2, 0}]

        // -----------------------------------------
        // ITERATION 1: Vertex 2 process hoga
        // -----------------------------------------

        // pq.poll() -> {2, 0}
        // node = 2, distance = 0

        // Vertex 2 ke neighbours: 0 and 1

        // Neighbour 0:
        // weight = 6
        // newDist = 0 + 6 = 6
        // 6 < dist[0] (INF) -> true
        // dist[0] = 6
        // pq.offer({0, 6})

        // Neighbour 1:
        // weight = 3
        // newDist = 0 + 3 = 3
        // 3 < dist[1] (INF) -> true
        // dist[1] = 3
        // pq.offer({1, 3})

        // Ab:
        // dist = [6, 3, 0]
        // pq = [{1, 3}, {0, 6}]
        // {1, 3} pehle niklega kyunki distance 3 < 6

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();
            // Minimum distance wali entry niklegi

            int node = curr[0];
            // Current vertex

            int distance = curr[1];
            // Source se current vertex tak distance

            if (distance != dist[node]) {
                continue;
            }
            // Agar queue mein purani distance wali entry hai,
            // toh us vertex ko dobara process nahi karenge

            for (ArrayList<Integer> edge : adj.get(node)) {

                int neighbour = edge.get(0);
                int weight = edge.get(1);

                int newDist = distance + weight;

                if (newDist < dist[neighbour]) {

                    dist[neighbour] = newDist;
                    pq.offer(new int[]{neighbour, newDist});
                }
            }

            // =========================================
            // ITERATION 2: Vertex 1 process hoga
            // =========================================

            // pq.poll() -> {1, 3}
            // node = 1, distance = 3

            // Neighbour 0:
            // weight = 1
            // newDist = 3 + 1 = 4
            // 4 < dist[0] (6) -> true
            // dist[0] = 4
            // pq.offer({0, 4})

            // Neighbour 2:
            // weight = 3
            // newDist = 3 + 3 = 6
            // 6 < dist[2] (0) -> false
            // dist[2] mein koi change nahi hoga

            // Ab:
            // dist = [4, 3, 0]
            // pq = [{0, 4}, {0, 6}]
            //
            // IMPORTANT:
            // Vertex 0 tak pehle distance 6 mila tha,
            // lekin ab ek chhota distance 4 mil gaya.
            // Isliye dist[0] update ho gaya.

            // =========================================
            // ITERATION 3: Vertex 0, distance 4
            // =========================================

            // pq.poll() -> {0, 4}
            // node = 0, distance = 4

            // Neighbour 1:
            // weight = 1
            // newDist = 4 + 1 = 5
            // 5 < dist[1] (3) -> false
            // Update nahi hoga

            // Neighbour 2:
            // weight = 6
            // newDist = 4 + 6 = 10
            // 10 < dist[2] (0) -> false
            // Update nahi hoga

            // Ab:
            // dist = [4, 3, 0]
            // pq = [{0, 6}]

            // =========================================
            // ITERATION 4: Purani entry {0, 6}
            // =========================================

            // pq.poll() -> {0, 6}
            // node = 0, distance = 6

            // Lekin dist[0] = 4 hai.
            // Queue ki entry {0, 6} purani ho chuki hai.

            // if (distance != dist[node])
            // if (6 != 4) -> true
            // continue execute hoga.
            // Vertex 0 ke neighbours dobara check nahi honge.

            // Ab pq empty hai, while loop stop ho jayega.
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

*Generated on: 13/12/2026, 11:07:06 am*