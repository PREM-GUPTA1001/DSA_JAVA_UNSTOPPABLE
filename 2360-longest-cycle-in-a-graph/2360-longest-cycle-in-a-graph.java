class Solution {
    public int longestCycle(int[] edges) {
         // logic isme mera y h start krte h node 0 se
         // check neighbour(3) unvisited mark visited
         // check neighbour(2) unvisited mark visited
         // check neighbour(4).. unvi... marked them visited
         // check neighbour(3)... again we get here at 3 means 
         // jha se chle the whi aa gye // 3 already visited h 
         // means jo already visited h waps se usi vertex (node) p 
         // aapn aa gye means cycle mil gyi 
         // Time --> V+e
        //  space --> V (visitd araay)
        int n = edges.length;

        int[] visitTime = new int[n];
        Arrays.fill(visitTime, -1);

        int time = 0;
        int ans = -1;

        for (int i = 0; i < n; i++) {

            // Already kisi traversal mein visit hua toh skip
            if (visitTime[i] != -1) continue;

            int node = i;
            int startTime = time;

            while (node != -1 && visitTime[node] == -1) {
                visitTime[node] = time++;
                node = edges[node];
            }

            // Node visited hai aur isi traversal mein visit hua tha
            if (node != -1 && visitTime[node] >= startTime) {
                ans = Math.max(ans, time - visitTime[node]);
            }
        }

        return ans;
    }
}
