class Solution {
    ArrayList<String> result = new ArrayList<>();

    public List<String> generateParenthesis(int n) {
        String curr = "";
        solve(curr, n);
        return result;
    }

    public boolean isValid(String str) {
        int count = 0;

        for (char ch : str.toCharArray()) {
            if (ch == '(') {
                count++;
            } else {
                count--;
            }

            if (count < 0) {
                return false;
            }
        }

        return count == 0;
    }

    public void solve(String curr, int n) {
        if (curr.length() == 2 * n) {
            if (isValid(curr)) {
                result.add(curr);
            }
            return;
        }

        solve(curr + '(', n);
        solve(curr + ')', n);
    }
}
