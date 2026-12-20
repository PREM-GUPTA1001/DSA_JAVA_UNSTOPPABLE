
import java.util.Arrays;

class Solution {
    public int longestCycle(int[] edges) {
/*
working :--
Sabse pehle total nodes count karenge aur visited array
banayenge, taaki pata chale kaunsa node pehle visit ho chuka
hai. Saath mein visitTime rakhenge, jisse pata chalega ki node
kis time par visit hua tha. Har unvisited node se traversal
start karenge aur uske neighbour par jaate rahenge. Agar koi
node dobara milta hai, toh check karenge ki woh isi traversal
mein mila hai ya kisi purani traversal mein. Agar isi traversal
mein mila, toh cycle mil gayi aur time - visitTime[node] se
cycle ki length nikal lenge. Har cycle ki length ko ans mein

maximum rakhenge. Agar koi cycle nahi mili, toh -1 return hoga.

  // edges = [3,3,4,2,3]
  // 0 se start karenge
  // 0 ka neighbour 3, phir 3 ka neighbour 2
  // 2 ka neighbour 4, phir 4 ka neighbour 3
  // Arre bhai, 3 dobara mil gaya!
  // Cycle: 3 -> 2 -> 4 -> 3
  // Cycle ki length = 3
*/

        int n = edges.length;

        boolean[] visited = new boolean[n];
        int[] visitTime = new int[n];
        Arrays.fill(visitTime, -1);

        int time = 0;
        int ans = -1;

        for (int i = 0; i < n; i++) {

            // Jo node pehle hi visit ho chuka hai, usse skip
            if (visited[i]) continue;

            int node = i;
            int startTime = time;

            while (node != -1 && !visited[node]) {

                // Current node ko visited mark kar diya
                visited[node] = true;

                // Node kis time par visit hua, woh store kiya
                visitTime[node] = time++;

                // Ab uske neighbour par chale jao
                node = edges[node];
            }

            // Already visited node mila, ab check karenge
            // ki woh isi traversal mein mila ya purani traversal mein
            if (node != -1 && visitTime[node] >= startTime) {

                // Isi traversal mein node dobara mila, toh cycle hai
                int length = time - visitTime[node];

                // Sabse lambi cycle ki length update kar do
               
                ans = Math.max(ans, length);
            }
        }

        return ans;
    }
}
