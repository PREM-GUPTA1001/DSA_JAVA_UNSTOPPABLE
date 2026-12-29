class Solution {
    public boolean buddyStrings(String s, String goal) {
        /*
        working :--
        
        received aur expected string same length 
        
        ki honi chahiye.

        Agar dono same hain toh duplicate character check krenge,
        
       
        kyunki same characters ko swap krne se string same rhegi.

        Agar different hain toh 2 positions find krenge jha characters
       
        alag hain, fir unko swap krke check krenge ki goal bni ya nhi.
        */
        // s-->abcd  g-->acbd
        // s-->aa    g-->aa  
        // s-->abc   g-->abc
        if (s.length() != goal.length()) return false;
// aa == aa 
        if (s.equals(goal)) {
// abc == abc
            for (int i = 0; i < s.length(); i++) { 
// 0 --> 2 --> 0 < 2
// i --> 0 ; i < 3
                for (int j = i + 1; j < s.length(); j++) { 
// 1 < 2 
// j --> 1 ; j < 3 
                    if (s.charAt(i) == s.charAt(j)) {
//                         
                        return true;
                    }
                }
            }
            return false;
        }

        int first = -1;
        int second = -1;
// s --> abcd || g --> acbd
// i --> 0 ; i < s.length() (4); i++
        for (int i = 0; i < s.length(); i++) {
// s.charAt(0) != goal.charAt(0) --> a == a --> skip aange bdho
// i --> 1 --> b != c  first = 1
// i --> 2 --> c != b  second = 2
            if (s.charAt(i) != goal.charAt(i)) {
                if (first == -1) {
                    first = i;
                } else if (second == -1) {
                    second = i;
                    // second = 0
                } else {
                    return false;
                }
            }
        }

        return second != -1
            && s.charAt(first) == goal.charAt(second)
            && s.charAt(second) == goal.charAt(first);
        // second != -1 && s.charAt(1) == goal.charAt(2)  
        // b == b
        // s.charAt(2) == goal.charAt(1)
        // c == c
        // true

    }
}