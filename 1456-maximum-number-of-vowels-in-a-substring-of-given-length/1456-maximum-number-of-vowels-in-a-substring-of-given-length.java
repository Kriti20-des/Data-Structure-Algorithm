class Solution {
    public int maxVowels(String s, int k) {

        int i = 0;
        int j = 0;
        int maxV = 0;
        int count = 0;

        while (j < s.length()) {

            if (isVowels(s.charAt(j))) {
                count++;
            }

            if (j - i + 1 == k) {

                maxV = Math.max(maxV, count);

                if (isVowels(s.charAt(i))) {
                    count--;
                }
                i++;
            }
            j++;
        }
        return maxV;
    }

    public boolean isVowels(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
    }
}
