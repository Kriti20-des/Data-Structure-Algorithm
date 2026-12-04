class Solution {

    Boolean[] dp;

    public boolean wordBreak(String s, List<String> wordDict) {

        dp = new Boolean[s.length() + 1];

        return solve(s, 0, wordDict);
    }

    private boolean solve(String s, int index, List<String> wordDict) {

        if (index == s.length()) {
            return true;
        }

        if (dp[index] != null) {
            return dp[index];
        }

        for (String word : wordDict) {

            int len = word.length();

            if (index + len <= s.length() &&
                s.substring(index, index + len).equals(word)) {

                if (solve(s, index + len, wordDict)) {
                    dp[index] = true;
                    return true;
                }
            }
        }
        dp[index] = false;
        return false;
    }
}
