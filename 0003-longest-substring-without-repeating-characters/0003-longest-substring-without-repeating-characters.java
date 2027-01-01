class Solution {
    public int lengthOfLongestSubstring(String s) {
       // longest substring 
/*
abcabcbb

a
-> set mein nhi h add
a --> len = 1

b --> set mein nhi h add
ab --> len = 2

c --> set mein nhi h add
abc --> len = 3

a --> mil gya duplicate
left se a remove leftpp
bca --> len = 3, maxLen = 3

b --> mil gya duplicate
left se b remove leftpp
cab --> len = 3

c --> mil gya duplicate
left se c remove left++
abc --> len = 3

b --> mil gya duplicate
left se a remove leftpp
b abhi bhi set mein h
left se b bhi remove  left++
cb --> len = 2, maxLen = 3

b --> mil gya duplicate
left se c remove  left++
b abhi bhi set mein h
left se b bhi remove  left++
b --> len = 1, maxLen = 3

string khtm ho gyi
return maxLen = 3
*/

     HashSet<Character> set = new HashSet<>();
        int left = 0 ;
        int maxLen = 0;

        for(int right = 0; right < s.length(); right++){
            // for removing or checking duplicates
           
            // if duplicates exists, shrink window from left
            while(set.contains(s.charAt(right))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}