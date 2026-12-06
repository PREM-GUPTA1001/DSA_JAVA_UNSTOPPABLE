class Solution {
    public int[] singleNumber(int[] nums) {

        int xor = 0;

        // Saare numbers ka XOR karenge.
        // Jo number 2 baar aayega, woh cancel ho jayega.
        // Example: [1, 2, 1, 3, 2, 5]
        // xor = 1 ^ 2 ^ 1 ^ 3 ^ 2 ^ 5 = 3 ^ 5 = 6

        for (int num : nums) {
            xor ^= num;
        }

        // xor = 6 (binary: 110)
        // Abhi dono unique numbers ka XOR mila hai.
        // Humein in dono numbers ko alag karna hai.
        //
        // xor & (-xor) se rightmost set bit milti hai.
        // 6  = 00000110
        // -6 = 11111010
        // AND= 00000010
        // rightmostBit = 2

        int rightmostBit = xor & (-xor);

        int num1 = 0;
        int num2 = 0;

        // Ab numbers ko 2 groups mein baant denge.
        // Jis number mein rightmostBit set hai, woh pehle group mein.
        // Baaki numbers doosre group mein.
        // Dono unique numbers alag-alag groups mein milenge.

        for (int num : nums) {

            if ((num & rightmostBit) != 0) {

                // Is group mein duplicate numbers XOR se cancel honge.
                num1 ^= num;

            } else {

                // Is group mein bhi duplicate numbers cancel honge.
                num2 ^= num;
            }
        }

        // Dono groups mein ek-ek unique number bachega.
        // num1 = 3, num2 = 5
        return new int[]{num1, num2};
    }
}