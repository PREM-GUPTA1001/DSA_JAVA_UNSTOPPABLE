## 01. Hamiltonian Path

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/hamiltonian-path2522/1)

### Problem Description

**Task:** Given an undirected graph represented by an adjacency list adj[][], find if a Hamiltonian path exists in the graph. A Hamiltonian path is a path in an undirected graph that visits each vertex exactly once.Examples:Input: adj[][] = [[1], [0, 2], [1, 3], [2]]Output: true

#### Examples

##### Example 1

- **Explanation:** There is no hamiltonian path in the given graph.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n!)
- **Expected Auxiliary Space Complexity:** O(n + m)

### Accepted Solutions (4)

#### Solution 1 (Java)

- **Submitted:** 2026-12-18 23:39:43
- **Status:** Correct
- **Marks:** 0

```java
class Solution {

    boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int node, int count) {
/*
working :--
Sbse pehle har vertex ko starting node maan kar try
karte hain, kyunki Hamiltonian Path kisi bhi vertex 
se start ho sakta hai. DFS mein current node ko 
visited mark karte hain, phir uske neighbours check
karte hain. Jo neighbour pehle visit nahi hua, us 
par `count + 1` ke saath recursive call karte hain.
Agar `count == adj.size()` ho jata hai, toh iska
matlab saare vertices exactly ek baar visit ho gaye 
aur hum `true` return kar dete hain. Agar aage koi 
path nahi milta, toh current node ko unvisited karke
backtrack karte hain aur doosra path try karte hain.
Agar kisi bhi starting node se Hamiltonian Path nahi 
milta, toh `false` return hota hai.

  // pehle node 0 , count se start krenge 
        // uska neighbour check krnge 
        // node 1 nikla count increment krenge
        // then uska neighbour check krenge 
        // 0 visited h skip kr denge
        // next neighbour p jaenge 2 jo unvisited hua 
        // node 2 p aae count increment -->3
        // uska unvisited neighbour p jaenge 3 
        // mark visited
        // coount --> 4 return true
        
    
*/
        // saare vertices visit ho gaye, path mil gaya
        if (count == adj.size()) return true;

        // current node ko visit kar liya
        vis[node] = true;

        // current node ke neighbours check karo
        for (int next : adj.get(node)) {

            // pehle visit nahi kiya toh aage jao
            if (!vis[next]) {
                if (dfs(adj, vis, next, count + 1)) {
                    return true;
                }
            }
        }

        // aage path nahi mila, toh wapas aakar doosra path try karo
        vis[node] = false;

        return false;
    }

    public boolean checkPath(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        // Hamiltonian Path kisi bhi vertex se start ho sakta hai
        for (int i = 0; i < n; i++) {

            boolean[] vis = new boolean[n];

            if (dfs(adj, vis, i, 1)) {
                return true;
            }
        }

        return false;
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-12-16 22:58:38
- **Status:** Correct
- **Marks:** 0

```java
class Solution {

    boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int node, int count) {
/*
working :--
Sbse pehle har vertex ko starting node maan kar try
karte hain, kyunki Hamiltonian Path kisi bhi vertex 
se start ho sakta hai. DFS mein current node ko 
visited mark karte hain, phir uske neighbours check
karte hain. Jo neighbour pehle visit nahi hua, us 
par `count + 1` ke saath recursive call karte hain.
Agar `count == adj.size()` ho jata hai, toh iska
matlab saare vertices exactly ek baar visit ho gaye 
aur hum `true` return kar dete hain. Agar aage koi 
path nahi milta, toh current node ko unvisited karke
backtrack karte hain aur doosra path try karte hain.
Agar kisi bhi starting node se Hamiltonian Path nahi 
milta, toh `false` return hota hai.
*/
        // saare vertices visit ho gaye, path mil gaya
        if (count == adj.size()) return true;

        // current node ko visit kar liya
        vis[node] = true;

        // current node ke neighbours check karo
        for (int next : adj.get(node)) {

            // pehle visit nahi kiya toh aage jao
            if (!vis[next]) {
                if (dfs(adj, vis, next, count + 1)) {
                    return true;
                }
            }
        }

        // aage path nahi mila, toh wapas aakar doosra path try karo
        vis[node] = false;

        return false;
    }

    public boolean checkPath(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        // Hamiltonian Path kisi bhi vertex se start ho sakta hai
        for (int i = 0; i < n; i++) {

            boolean[] vis = new boolean[n];

            if (dfs(adj, vis, i, 1)) {
                return true;
            }
        }

        return false;
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-12-14 22:09:12
- **Status:** Correct
- **Marks:** 0

```java
class Solution {

    boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int node, int count) {
/*
working :--
Sbse pehle har vertex ko starting node maan kar try
karte hain, kyunki Hamiltonian Path kisi bhi vertex 
se start ho sakta hai. DFS mein current node ko 
visited mark karte hain, phir uske neighbours check
karte hain. Jo neighbour pehle visit nahi hua, us 
par `count + 1` ke saath recursive call karte hain.
Agar `count == adj.size()` ho jata hai, toh iska
matlab saare vertices exactly ek baar visit ho gaye 
aur hum `true` return kar dete hain. Agar aage koi 
path nahi milta, toh current node ko unvisited karke
backtrack karte hain aur doosra path try karte hain.
Agar kisi bhi starting node se Hamiltonian Path nahi 
milta, toh `false` return hota hai.
*/
        // saare vertices visit ho gaye, path mil gaya
        if (count == adj.size()) return true;

        // current node ko visit kar liya
        vis[node] = true;

        // current node ke neighbours check karo
        for (int next : adj.get(node)) {

            // pehle visit nahi kiya toh aage jao
            if (!vis[next]) {
                if (dfs(adj, vis, next, count + 1)) {
                    return true;
                }
            }
        }

        // aage path nahi mila, toh wapas aakar doosra path try karo
        vis[node] = false;

        return false;
    }

    public boolean checkPath(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        // Hamiltonian Path kisi bhi vertex se start ho sakta hai
        for (int i = 0; i < n; i++) {

            boolean[] vis = new boolean[n];

            if (dfs(adj, vis, i, 1)) {
                return true;
            }
        }

        return false;
    }
}
```

#### Solution 4 (Java)

- **Submitted:** 2026-12-14 21:40:07
- **Status:** Correct
- **Marks:** 4

```java
class Solution {

    boolean dfs(ArrayList<ArrayList<Integer>> adj, boolean[] vis, int node, int count) {

        // saare vertices visit ho gaye, path mil gaya
        if (count == adj.size()) return true;

        // current node ko visit kar liya
        vis[node] = true;

        // current node ke neighbours check karo
        for (int next : adj.get(node)) {

            // pehle visit nahi kiya toh aage jao
            if (!vis[next]) {
                if (dfs(adj, vis, next, count + 1)) {
                    return true;
                }
            }
        }

        // aage path nahi mila, toh wapas aakar doosra path try karo
        vis[node] = false;

        return false;
    }

    public boolean checkPath(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();

        // Hamiltonian Path kisi bhi vertex se start ho sakta hai
        for (int i = 0; i < n; i++) {

            boolean[] vis = new boolean[n];

            if (dfs(adj, vis, i, 1)) {
                return true;
            }
        }

        return false;
    }
}
```

*Generated on: 18/12/2026, 11:40:03 pm*