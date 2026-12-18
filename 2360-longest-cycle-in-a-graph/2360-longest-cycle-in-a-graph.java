class Solution {
    public int longestCycle(int[] edges) {
        int n = edges.length;

        boolean[] visited = new boolean[n];
        int[] visitTime = new int[n];

        Arrays.fill(visitTime, -1);

        int time = 0;
        int ans = -1;

        for (int i = 0; i < n; i++) {

            // Jo node pehle hi visit ho chuka hai, usse skip karo
            if (visited[i]) continue;

            int node = i;
            int startTime = time;

            while (node != -1 && !visited[node]) {

                // Neighbour ko visited mark kiya
                visited[node] = true;

                // Kis time par visit kiya, wo store kiya
                visitTime[node] = time++;

                // Ab uske neighbour par jao
                node = edges[node];
            }

            // Agar wapas kisi visited node par aaye
            if (node != -1 && visitTime[node] >= startTime) {

                // Cycle ki length = current time - node ka visit time
                int length = time - visitTime[node];

                ans = Math.max(ans, length);
            }
        }

        return ans;
    }
}