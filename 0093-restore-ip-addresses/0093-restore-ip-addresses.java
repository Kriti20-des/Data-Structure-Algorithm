class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();

        backtrack(s, 0, new ArrayList<>(), result);

        return result;
    }

    private void backtrack(String s, int index, List<String> parts, List<String> result) {

        if (parts.size() == 4) {
            if (index == s.length()) {
                result.add(String.join(".", parts));
            }
            return;
        }

        for (int end = index;
             end < Math.min(index + 3, s.length());
             end++) {

            String part = s.substring(index, end + 1);

            if (part.length() > 1 && part.charAt(0) == '0') {
                break;
            }

            if (Integer.parseInt(part) > 255) {
                break;
            }

            parts.add(part);

            backtrack(s, end + 1, parts, result);

            parts.remove(parts.size() - 1);
        }
    }
}
