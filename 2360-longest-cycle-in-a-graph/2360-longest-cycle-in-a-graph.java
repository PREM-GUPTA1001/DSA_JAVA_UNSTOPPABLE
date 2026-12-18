
import java.util.Arrays;

class Solution {
    public int longestCycle(int[] edges) {

        // i/p: edges = [3,3,4,2,3]
        // Matlab:
        // 0 -> 3
        // 1 -> 3
        // 2 -> 4
        // 3 -> 2
        // 4 -> 3
        //
        // Graph mein 5 nodes hain: 0,1,2,3,4
        // Cycle hai: 2 -> 4 -> 3 -> 2
        // Is cycle ki length = 3

        int n = edges.length; // n = 5, kyunki total 5 nodes hain

        boolean[] visited = new boolean[n];
        // visited = [false,false,false,false,false]
        // Abhi koi node visit nahi hua hai

        int[] visitTime = new int[n];
        Arrays.fill(visitTime, -1);
        // visitTime = [-1,-1,-1,-1,-1]
        // -1 ka matlab abhi node visit nahi hua

        int time = 0;
        // Har naye node ko visit karne par time badhega

        int ans = -1;
        // Abhi koi cycle nahi mili, isliye -1

        for (int i = 0; i < n; i++) {

            // i = 0 se start karte hain
            // visited[0] = false, toh traversal start karenge

            if (visited[i]) continue;

            int node = i;
            int startTime = time;
            // node = 0
            // startTime = 0, kyunki time abhi 0 hai

            while (node != -1 && !visited[node]) {

                // node = 0
                // visited[0] = false, toh visit kar liya
                visited[node] = true;
                visitTime[node] = time++;
                // visitTime[0] = 0
                // time = 1
                // Ab neighbour: edges[0] = 3

                node = edges[node];

                // node = 3
                // visited[3] = false, toh visit kar liya
                // visitTime[3] = 1
                // time = 2
                // Ab neighbour: edges[3] = 2

                // node = 2
                // visited[2] = false, toh visit kar liya
                // visitTime[2] = 2
                // time = 3
                // Ab neighbour: edges[2] = 4

                // node = 4
                // visited[4] = false, toh visit kar liya
                // visitTime[4] = 3
                // time = 4
                // Ab neighbour: edges[4] = 3

                // node = 3 dobara mila!
                // visited[3] = true, toh while loop ruk jayega
            }

            // Ab node = 3
            // visitTime[3] = 1
            // startTime = 0
            //
            // visitTime[3] >= startTime
            // 1 >= 0, true!
            // Matlab node 3 isi traversal mein visit hua tha
            //
            // Cycle: 3 -> 2 -> 4 -> 3
            // time = 4
            // visitTime[3] = 1
            // length = 4 - 1 = 3
            //
            // ans = max(-1, 3) = 3

            if (node != -1 && visitTime[node] >= startTime) {
                int length = time - visitTime[node];
                ans = Math.max(ans, length);
            }

            // Ab i = 1
            // visited[1] = false, toh node 1 se start karenge
            // 1 -> 3
            // Lekin node 3 pehle hi visit ho chuka hai
            // Aur visitTime[3] = 1, jabki startTime = 4
            // 1 >= 4 false
            // Matlab ye kisi purani traversal ka node hai
            // Isliye nayi cycle count nahi hogi

            // Ab i = 2, 3, 4
            // Ye sab already visited hain, toh skip ho jayenge

        }

        return ans; // Output = 3
    }
}
