class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int k = s1.length();

        if (s1.length() > s2.length()) {
            return false;
        }

        int[] s1Freq = new int[26];
        int[] s2Freq = new int[26];

        for (int i = 0; i < k; i++) {
            s1Freq[s1.charAt(i) - 'a']++;
        }

        int i = 0;

        for (int j = 0; j < s2.length(); j++) {

            s2Freq[s2.charAt(j) - 'a']++;

            if (j - i + 1 == k) {

                if (Arrays.equals(s1Freq, s2Freq)) {
                    return true;
                }
                s2Freq[s2.charAt(i) - 'a']--;
                i++;
            }
        }
        return false;
    }
}
