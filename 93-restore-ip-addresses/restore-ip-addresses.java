class Solution {

    public List<String> restoreIpAddresses(String s) {

        List<String> result = new ArrayList<>();

        backtrack(s, 0, 0, new StringBuilder(), result);

        return result;
    }

    private void backtrack(String s,
                           int index,
                           int parts,
                           StringBuilder current,
                           List<String> result) {

        if (parts == 4 && index == s.length()) {
            result.add(current.toString());
            return;
        }

        if (parts == 4 || index == s.length()) {
            return;
        }

        int length = current.length();

        for (int len = 1; len <= 3 && index + len <= s.length(); len++) {

            String segment = s.substring(index, index + len);

            if (segment.length() > 1 && segment.charAt(0) == '0') {
                break;
            }

            int value = Integer.parseInt(segment);

            if (value > 255) {
                continue;
            }

            if (length > 0) {
                current.append('.');
            }

            current.append(segment);

            backtrack(
                    s,
                    index + len,
                    parts + 1,
                    current,
                    result
            );

            current.setLength(length);
        }
    }
}