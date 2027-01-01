## 01. Smallest Window Length with All

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/smallest-distant-window3132/1?utm=codolio)

### Problem Description

**Task:** Given a string s, your task is to find the length of the smallest window that contains all the characters of the given string at least once.Example:Input: s = "aabcbcdbca"

#### Examples

##### Example 1

- **Output:**
```text
4
```
- **Explanation:** Sub-String "dbca" has the smallest length that contains all the characters of string s.

##### Example 2

- **Input:**
```text
s = "aaab"
```
- **Output:**
```text
7
```
- **Explanation:** There are multiple substring with smallest length that contains all characters of string s, "eksforg" and "ksforge".

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (1)

#### Solution 1 (Java)

- **Submitted:** 2027-01-02 00:04:40
- **Status:** Correct
- **Marks:** 4

```java
import java.util.*;

class Solution {
    public int findSubString(String s) {

        /*
        working :--
        Pehle HashSet se poori string ke distinct characters count kar liye.
        Ab sliding window chalayenge aur HashMap mein har character ki
        frequency rakhenge.

        Jab window mein saare distinct characters aa jaayenge,
        tab answer update karenge aur left se window chhoti karenge.
        Agar koi character poori tarah remove ho gaya, toh window
        dobara invalid ho jaayegi.
        */

        HashSet<Character> set = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            set.add(s.charAt(i));
        }

        int distinct = set.size();

        HashMap<Character, Integer> map = new HashMap<>();
        int left = 0;
        int minLen = s.length();

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);

            // Saare distinct characters window mein aa gaye
            while (map.size() == distinct) {

                minLen = Math.min(minLen, right - left + 1);

                char leftChar = s.charAt(left);
                map.put(leftChar, map.get(leftChar) - 1);

                // Character ki frequency zero hui toh remove kar do
                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }
        }

        return minLen;
    }
}
```

*Generated on: 2/1/2027, 12:04:57 am*