import java.util.*;

class Solution {
    public int findLUSlength(String[] strs) {
        int longest = -1;

        for (int i = 0; i < strs.length; i++) {
            boolean isSubsequence = false;

            for (int j = 0; j < strs.length; j++) {
                if (i != j && isSubsequence(strs[i], strs[j])) {
                    isSubsequence = true;
                    break;
                }
            }

            if (!isSubsequence) {
                longest = Math.max(longest, strs[i].length());
            }
        }

        return longest;
    }

    private boolean isSubsequence(String small, String large) {
        int index = 0;

        for (char c : large.toCharArray()) {
            if (index < small.length() && small.charAt(index) == c) {
                index++;
            }
        }

        return index == small.length();
    }
}