class Solution {
    public String minWindow(String s, String p) {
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