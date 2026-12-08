import java.util.*;

class Solution {
    public int[][] kClosest(int[][] points, int k) {

        // Origin fixed hai: (0,0)
        // Har point ki distance calculate karke compare karenge

        Arrays.sort(points, (a, b) -> {
            // Point a ki origin se squared distance
            int distA = a[0] * a[0] + a[1] * a[1];

            // Point b ki origin se squared distance
            int distB = b[0] * b[0] + b[1] * b[1];

            // Smaller distance wala point pehle aayega
            return Integer.compare(distA, distB);
        });

        // Sorting ke baad pehle k points closest hain
        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            result[i] = points[i];
        }

        // K closest points return karenge
        return result;
    }
}