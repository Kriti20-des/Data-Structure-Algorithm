class Solution {
    public boolean checkIfCanBreak(String s1, String s2) {
        int[] count = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }

        boolean s1CanBreak = true;
        boolean s2CanBreak = true;
        int diff = 0;

        for (int c : count) {
            diff += c;                       
            if (diff < 0) s1CanBreak = false; 
            if (diff > 0) s2CanBreak = false;
        }

        return s1CanBreak || s2CanBreak;
    }
}