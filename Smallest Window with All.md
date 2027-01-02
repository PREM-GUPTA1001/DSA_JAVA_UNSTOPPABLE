## 01. Smallest Window with All

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/smallest-window-in-a-string-containing-all-the-characters-of-another-string-1587115621/1?utm=codolio)

### Problem Description

**Task:** Given two strings s and p, find the smallest substring in s consisting of all the characters (including duplicates) of the string p. Return empty string in case no such substring is present. If there are multiple such substring of the same length found, return the one with the least starting index.Examples:Input: s = "timetopractice", p = "toc"

#### Examples

##### Example 1

- **Output:**
```text
"toprac"
```
- **Explanation:** "toprac" is the smallest substring in which "toc" can be found.

##### Example 2

- **Input:**
```text
s = "zoomlazapzo", p = "oza"
```
- **Output:**
```text
""
```
- **Explanation:** No substring is present containing all characters of p.

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n)
- **Expected Auxiliary Space Complexity:** O(1)

### Accepted Solutions (3)

#### Solution 1 (Java)

- **Submitted:** 2027-01-02 23:57:52
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public static String minWindow(String s, String p) {
        /* working :--
           Pehle p ke characters ki frequency store kar lenge.
           right se window ko bada karenge aur characters match karenge.
           Jab p ke saare characters mil jaayein, left se window
           chhoti karenge aur minimum length wala answer save kar lenge.
        */
/*
Input: s = "zoomlazapzo", p = "oza"
Output: "apzo"
apzo smallest SS in which OZA can be found
*/
        if (p.length() > s.length()) return "";
// 3 !> 12 so aange bdho
        int[] freq = new int[256];
// freq[256] = [0,0....]
        for (char ch : p.toCharArray()) {
            freq[ch]++;
        }
// freq[(int)o,z,a] = 1;

        int left = 0, count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
// ch = z
// ch = o
// ch = o
// ch = m 
// ch = l
// ch = a
// ch = z

            if (freq[ch] > 0) {
                count++;
            }
// freq[z] --> 1 > 0 --> c--> 1
// freq[o] --> 1 > 0 --> c--> 1 --> 2
// freq[o] --> 1 --> 0 !> 0 --> c--> 1 --> 2
// freq[m] --> 0 !> 0 
// freq[l] --> 0 !> 0 
// freq[a] --> 1 > 0  --> c --> 3 == p.length() (3 == 3)
// freq[z] --> 1 > 0 --> c --> 2 --> 3
            freq[ch]--;
// freq[z] --> 0`
// freq[o] --> 0 
// freq[o] --> -1
// freq[m] --> -1
// freq[l] --> -1
// freq[a] --> -1
// freq[z] --> 0
            while (count == p.length()) {
// 3 == 3 --> 2 != p.length()
// 3 == 3
// 6 - 1 + 1 = 6 < 6 --> fal

                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
// 5 - 0 + 1 = 6 < min --> tr 
// minlen = 6
// start = 0

// 6 - 1 + 1 = 6 < 6 --> fal
// 6 - 2 + 1 = 5 < 6 --> true -->min = 5; start = 2
// 6 - 3 + 1 = 4 < 6 --> true -->min = 4;
                char leftChar = s.charAt(left);
                freq[leftChar]++;

// leftChar = z
// freq[z]++ --> 1

// leftChar = o
// freq[o]++ --> 0

// lc = o
// freq[o]++ --> freq[o] = 0

                if (freq[leftChar] > 0) {
                    count--;
                }
// freq[z] > 0 --> c --> 2
// freq[o]
                left++;
// left = 1
// left = 2
// l = 3
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
```

#### Solution 2 (Java)

- **Submitted:** 2027-01-02 22:55:56
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
    public static String minWindow(String s, String p) {
        /* working :--
           Pehle p ke characters ki frequency store kar lenge.
           right se window ko bada karenge aur characters match karenge.
           Jab p ke saare characters mil jaayein, left se window
           chhoti karenge aur minimum length wala answer save kar lenge.
        */
/*
Input: s = "zoomlazapzo", p = "oza"
Output: "apzo"
apzo smallest SS in which OZA can be found
*/
        if (p.length() > s.length()) return "";
// 3 !> 12 so aange bdho
        int[] freq = new int[256];
// freq[256] = [0,0....]
        for (char ch : p.toCharArray()) {
            freq[ch]++;
        }
// freq[(int)o,z,a] = 1;

        int left = 0, count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
// ch = z
// ch = o
            if (freq[ch] > 0) {
                count++;
            }
// freq[z] --> 1 > 0 --> c--> 1

            freq[ch]--;
// freq[z] --> 0
            while (count == p.length()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    count--;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
```

#### Solution 3 (Java)

- **Submitted:** 2027-01-02 22:31:49
- **Status:** Correct
- **Marks:** 8

```java
class Solution {
    public static String minWindow(String s, String p) {
        /* working :--
           Pehle p ke characters ki frequency store kar lenge.
           right se window ko bada karenge aur characters match karenge.
           Jab p ke saare characters mil jaayein, left se window
           chhoti karenge aur minimum length wala answer save kar lenge.
        */

        if (p.length() > s.length()) return "";

        int[] freq = new int[256];

        for (char ch : p.toCharArray()) {
            freq[ch]++;
        }

        int left = 0, count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            if (freq[ch] > 0) {
                count++;
            }
            freq[ch]--;

            while (count == p.length()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);
                freq[leftChar]++;

                if (freq[leftChar] > 0) {
                    count--;
                }

                left++;
            }
        }

        return minLen == Integer.MAX_VALUE
                ? ""
                : s.substring(start, start + minLen);
    }
}
```

*Generated on: 2/1/2027, 11:58:11 pm*