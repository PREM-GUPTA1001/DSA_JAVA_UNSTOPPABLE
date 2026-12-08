## 01. Search Pattern

The problem can be found at the following link: [Question Link](https://www.geeksforgeeks.org/problems/search-pattern0205/1)

### Problem Description

**Task:** Given two strings, a text string txt and a pattern string pat, both consisting of lowercase English alphabets. Return the starting indices (0-based) of all the occurrences of the pattern string pat in the text string txt.Note: Return an empty list in case of no occurrences of pattern.Examples:Input: txt = "geeksforgeeks", pat = "geek"

#### Examples

##### Example 1

- **Output:**
```text
[0, 8]
```
- **Explanation:** The string "geek" occurs twice in txt, one starts at index 0 and the other at index 8.

##### Example 2

- **Input:**
```text
txt = "abesdu", pat = "edu"
```
- **Output:**
```text
[0, 9, 12]
```

### Time and Auxiliary Space Complexity

- **Expected Time Complexity:** O(n + m)
- **Expected Auxiliary Space Complexity:** O(m)

### Accepted Solutions (4)

#### Solution 1 (Java)

- **Submitted:** 2026-12-08 22:23:15
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
	ArrayList<Integer> search(String pat, String txt) {
		// TC:--g e e k
		// i:-- 0 1 2 3
		// lps-  0 0 0 0
		// 0 size k lps always 0 hi hota h isliye aapn 1 se
		// start krte h
		
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		int[] lps = new int[pat.length()];
		ArrayList<Integer> ans = new ArrayList<>();
		int len = 0; // initial aapn lekr chlenge ki lps abhi tk 0 len k mila h
		int i = 1;
		
		while (i < pat.length()){
		    // jb match kr jae tb
		    if(pat.charAt(i) == pat.charAt(len)){
		        lps[i] = ++len;
		        i++;
		    }
		    // agar len 0 n hui aur aange mismatch hua tb
		    // aapn back jaakr fhr se prefix suffix k match k try krte h
		    else if(len != 0){
		        len = lps[len - 1];
// Yahan back kyun gaye? Kyunki A A match hua tha, 
//lekin mismatch ke baad hum check karte hain ki us 
//matched part ka koi chhota prefix dobara useful ho 
//sakta hai ya nahi. LPS batata hai kitna chhota prefix 
//reuse kar sakte hain.
		    }
		  //  at last mismatch hote hote vo fhr if match n hua tb
		  else{
		      lps[i] = 0;
		      i++;
		  }
		}
		//i
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a --> j
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		// now ab pattern match krenge text k andr
// 	toh last LPS value batati hai ki kitne characters ka prefix dobara use ho sakta hai. j = lps[j - 1] use karne se overlapping matches bhi mil sakte hain.
    int j = 0; // pattern k liye ho gya
    i = 0;// text k liye ho gya
		while(i < txt.length()){
		    // jb hamara pattern k character text k character se match kr jae
		    if(txt.charAt(i) == pat.charAt(j)){
		        i++;
		        j++;
		        // geek == geek --> i,j --> at 4
		    }
		    // jb duplicates mismatch create kre aur patt k index non zero ho tb aapn uske pehle wala character k side jaate h check krne ky fhr se new pattern exist krta h y nhi
		    else if(j != 0){
		        j = lps[j - 1];
// Pattern: A B A B C
// Index:   0 1 2 3 4
// LPS:     0 0 1 2 0


// Ab j = 4 hai aur mismatch ho gaya.

// Step 1: j - 1 kyun?
// j = 4
// j - 1 = 3

// lps[3] = 2


// Ab j = 2 ho gaya. Matlab pehle 4 characters match hue'
//the, unmein se 2 characters ka prefix dobara reuse ho sakta hai.
		    }
		    else {
		        // jb mismatch ho tb text k index increment krte h 
		        i++;
		    }
		    if(j == pat.length()){
		        ans.add(i - j);// uska find wala index add kr denge 
		        // ans --> 0,9 12
		        j = lps[j - 1];
		    }
		}
		return ans;
		}
}
```

#### Solution 2 (Java)

- **Submitted:** 2026-11-09 23:50:51
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
	ArrayList<Integer> search(String pat, String txt) {
		// TC:--g e e k
		// i:-- 0 1 2 3
		// lps-  0 0 0 0
		// 0 size k lps always 0 hi hota h isliye aapn 1 se
		// start krte h
		
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		int[] lps = new int[pat.length()];
		ArrayList<Integer> ans = new ArrayList<>();
		int len = 0; // initial aapn lekr chlenge ki lps abhi tk 0 len k mila h
		int i = 1;
		
		while (i < pat.length()){
		    // jb match kr jae tb
		    if(pat.charAt(i) == pat.charAt(len)){
		        lps[i] = ++len;
		        i++;
		    }
		    // agar len 0 n hui aur aange mismatch hua tb
		    // aapn back jaakr fhr se prefix suffix k match k try krte h
		    else if(len != 0){
		        len = lps[len - 1];
		    }
		  //  at last mismatch hote hote vo fhr if match n hua tb
		  else{
		      lps[i] = 0;
		      i++;
		  }
		}
		//i
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a --> j
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		// now ab pattern match krenge text k andr
// 	toh last LPS value batati hai ki kitne characters ka prefix dobara use ho sakta hai. j = lps[j - 1] use karne se overlapping matches bhi mil sakte hain.
    int j = 0; // pattern k liye ho gya
    i = 0;// text k liye ho gya
		while(i < txt.length()){
		    // jb hamara pattern k character text k character se match kr jae
		    if(txt.charAt(i) == pat.charAt(j)){
		        i++;
		        j++;
		        // geek == geek --> i,j --> at 4
		    }
		    // jb duplicates mismatch create kre aur patt k index non zero ho tb aapn uske pehle wala character k side jaate h check krne ky fhr se new pattern exist krta h y nhi
		    else if(j != 0){
		        j = lps[j - 1];
		    }
		    else {
		        // jb mismatch ho tb text k index increment krte h 
		        i++;
		    }
		    if(j == pat.length()){
		        ans.add(i - j);// uska find wala index add kr denge 
		        // ans --> 0,9 12
		        j = lps[j - 1];
		    }
		}
		return ans;
		}
}
```

#### Solution 3 (Java)

- **Submitted:** 2026-11-09 23:24:20
- **Status:** Correct
- **Marks:** 0

```java
class Solution {
	ArrayList<Integer> search(String pat, String txt) {
		// TC:--g e e k
		// i:-- 0 1 2 3
		// lps-  0 0 0 0
		// 0 size k lps always 0 hi hota h isliye aapn 1 se
		// start krte h
		
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		int[] lps = new int[pat.length()];
		ArrayList<Integer> ans = new ArrayList<>();
		int len = 0; // initial aapn lekr chlenge ki lps abhi tk 0 len k mila h
		int i = 1;
		
		while (i < pat.length()){
		    // jb match kr jae tb
		    if(pat.charAt(i) == pat.charAt(len)){
		        lps[i] = ++len;
		        i++;
		    }
		    // agar len 0 n hui aur aange mismatch hua tb
		    // aapn back jaakr fhr se prefix suffix k match k try krte h
		    else if(len != 0){
		        len = lps[len - 1];
		    }
		  //  at last mismatch hote hote vo fhr if match n hua tb
		  else{
		      lps[i] = 0;
		      i++;
		  }
		}
		//i
		// tc:-- a a b a a c a a d a  a  b  a  a  b a
		// i:--  0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15
		// now we create an lps for patt
		// patt--> a a b a --> j
		// i ----> 0 1 2 3
		// lps --> 0 1 0 1
		// now ab pattern match krenge text k andr
    int j = 0; // pattern k liye ho gya
    i = 0;// text k liye ho gya
		while(i < txt.length()){
		    // jb hamara pattern k character text k character se match kr jae
		    if(txt.charAt(i) == pat.charAt(j)){
		        i++;
		        j++;
		        // geek == geek --> i,j --> at 4
		    }
		    // jb duplicates mismatch create kre aur patt k index non zero ho tb aapn uske pehle wala character k side jaate h check krne ky fhr se new pattern exist krta h y nhi
		    else if(j != 0){
		        j = lps[j - 1];
		    }
		    else {
		        // jb mismatch ho tb text k index increment krte h 
		        i++;
		    }
		    if(j == pat.length()){
		        ans.add(i - j);// uska find wala index add kr denge 
		        // ans --> 0,
		        j = lps[j - 1];
		    }
		}
		return ans;
		}
}
```

#### Solution 4 (Java)

- **Submitted:** 2026-11-07 21:42:24
- **Status:** Correct
- **Marks:** 8

```java
import java.util.*;

class Solution {
    ArrayList<Integer> search(String pat, String txt) {

        ArrayList<Integer> ans = new ArrayList<>();

        int n = txt.length();
        int m = pat.length();

        if (m > n) return ans;

        int[] lps = new int[m];

        // Step 1: LPS array
        int len = 0;
        int i = 1;

        while (i < m) {

            if (pat.charAt(i) == pat.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } 
            else if (len != 0) {
                len = lps[len - 1];
            } 
            else {
                lps[i] = 0;
                i++;
            }
        }

        // Step 2: Pattern searching
        i = 0;
        int j = 0;

        while (i < n) {

            if (txt.charAt(i) == pat.charAt(j)) {
                i++;
                j++;
            } 
            else if (j != 0) {
                j = lps[j - 1];
            } 
            else {
                i++;
            }

            if (j == m) {
                ans.add(i - j);
                j = lps[j - 1];
            }
        }

        return ans;
    }
}
```

*Generated on: 8/12/2026, 10:23:37 pm*