class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // Input: points = [[1,3],[-2,2]], k = 1
// Output: [[-2,2]]

// dis 0th index from origin(0,0) -->  1-0)^2 + (3 - 0)^2 = 1^2 + 3^2 = 10
// dis 1st index from origin(0,0) --> -2 -0)^2 + (2 - 0)^2 = -2^2 + 2^2 = 8

// so we directly go for squares of these two indexes

// 1,3 --> 1 *1 + 3 * 3 = 10
// -2,2 --> -2 * -2 + 2 * 2 = 4 + 4 = 8
// 8 < 10 -->  -2,2 --> 2nd row pehle aae as comp to 1st one
    // hume points ko  8
    // so we sort the points based on the distance 
    Arrays.sort(points, (a, b) -> Integer.compare(a[0] *  a[0] + a[1] * a[1],b[0] *  b[0] + b[1] * b[1]));

    // -2,2 --> 1,3
    // now make 2D array having k no. of rows and each rows having 2 cols
    int[][] ans = new int[k][2];

    // adding closest k no. of rows to arrays
    for(int i = 0; i < k; i++){
        ans[i] = points[i]; 
    }
    
    return ans;
    }
}