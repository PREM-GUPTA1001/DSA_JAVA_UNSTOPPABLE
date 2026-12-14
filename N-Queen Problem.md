## 01. N-Queen Problem

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/n-queen-problem0315/1)

### Problem Description

**Task:** The N-Queens puzzle is the problem of placing N queens on an N * N chessboard such that no two queens attack each other. Two queens attack each other if they are placed in the same row, the same column, or the same diagonal.
Given an integer n representing the number of queens, find all distinct solutions to this puzzle. Each solution should be represented as an array of size n, where the ith element (1-based indexing) denotes the column position of the queen placed in the ith row.

> **Note:** You may return the solutions in any order.

#### Examples

##### Example 1

- **Input:**
```text
n = 1
```
- **Output:**
```text
[1]
```
- **Explanation:** Only one queen can be placed in the single cell available.

##### Example 2

- **Input:**
```text
n = 4
```
- **Output:**
```text
[[2, 4, 1, 3], [3, 1, 4, 2]]
```
- **Explanation:** There are 2 possible solutions for n = 4.

##### Example 3

- **Input:**
```text
n = 3
```
- **Output:**
```text
[]
```
- **Explanation:** There are no possible solutions for n = 3.

#### Constraints

- **1.** `1 ≤ n ≤ 10`

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n!)
- **Expected Auxiliary Space Complexity:** O(n^2)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2026-12-14 21:25:11
- **Status:** Correct
- **Marks:** 8

```java
class Solution {
    public ArrayList<ArrayList<Integer>> nQueen(int n) {

        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        // ans = []  --> saare valid solutions store honge

        int[] board = new int[n];
        // board = [0, 0, 0, 0]
        // Har index = row, value = queen ka column (0-based)

        solve(0, n, board, ans);
        // D run solve(row=0, n=4, board, ans)
        // Row 0 se queen place karna start

        return ans;
    }

    void solve(int row, int n, int[] b,
               ArrayList<ArrayList<Integer>> ans) {

        if (row == n) {
            // row = 4 means saari 4 rows mein queen place ho gayi
            // Example: b = [1, 3, 0, 2]

            ArrayList<Integer> temp = new ArrayList<>();

            for (int c : b) temp.add(c + 1);
            // c = 1 -> temp = [2]
            // c = 3 -> temp = [2, 4]
            // c = 0 -> temp = [2, 4, 1]
            // c = 2 -> temp = [2, 4, 1, 3]
            // +1 kyunki GFG output 1-based column positions maangta hai

            ans.add(temp);
            // ans = [[2, 4, 1, 3]]
            return;
        }

        for (int col = 0; col < n; col++) {
            // Current row ke har column ko try karo

            if (isSafe(row, col, b)) {
                // Check: same column ya diagonal mein queen toh nahi?

                b[row] = col;
                // Example:
                // row=0, col=0 -> b = [0, 0, 0, 0]
                // row=1, col=2 -> b = [0, 2, 0, 0]
                // row=2, col=3 -> b = [0, 2, 3, 0]
                // Lekin is branch mein row=3 par safe column nahi milta

                solve(row + 1, n, b, ans);
                // Next row mein jao
                // Valid branch ka example: b = [1, 3, 0, 2]
                // row=4 hote hi complete solution ans mein add hoga

                // Is code mein explicit undo nahi hai:
                // b[row] ko dobara overwrite kar diya jaata hai
                // jab us row mein next safe column try hota hai.
                // Neeche ki rows ki purani values ignore hoti hain,
                // kyunki isSafe() sirf pehle wali rows check karta hai.
            }
        }
    }

    boolean isSafe(int row, int col, int[] b) {

        for (int i = 0; i < row; i++) {
            // Sirf previous rows check hongi

            if (b[i] == col ||
                Math.abs(b[i] - col) == Math.abs(i - row)) {
                // b[i] == col:
                // Same column mein queen hai -> unsafe
                //
                // Row difference == column difference:
                // Same diagonal -> unsafe

                return false;
            }
        }

        return true;
        // koi bh. conflict nahi mila -> queen safe hai
    }
}

// TC: O(N! * N) — commonly used upper bound
// SC: O(N) auxiliary space, output exclude karke
```

*Generated on: 14/12/2026, 9:27:51 pm*