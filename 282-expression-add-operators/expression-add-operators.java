import java.util.*;

class Solution {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        backtrack(num, target, 0, 0, 0, "", result);
        return result;
    }

    private void backtrack(String num, int target, int index, long value, long prev, String expression, List<String> result) {
        if (index == num.length()) {
            if (value == target) {
                result.add(expression);
            }
            return;
        }

        for (int i = index; i < num.length(); i++) {
            if (i > index && num.charAt(index) == '0') break;

            String currentStr = num.substring(index, i + 1);
            long current = Long.parseLong(currentStr);

            if (index == 0) {
                backtrack(num, target, i + 1, current, current, currentStr, result);
            } else {
                backtrack(num, target, i + 1, value + current, current, expression + "+" + currentStr, result);
                backtrack(num, target, i + 1, value - current, -current, expression + "-" + currentStr, result);
                backtrack(num, target, i + 1, value - prev + prev * current, prev * current, expression + "*" + currentStr, result);
            }
        }
    }
}