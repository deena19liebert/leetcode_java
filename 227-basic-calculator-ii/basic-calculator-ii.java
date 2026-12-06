class Solution {
    public int calculate(String s) {
        int n = s.length();
        int result = 0, current = 0, prev = 0;
        char operator = '+';

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                current = current * 10 + (c - '0');
            }

            if ((!Character.isDigit(c) && c != ' ') || i == n - 1) {
                if (operator == '+') {
                    result += prev;
                    prev = current;
                } else if (operator == '-') {
                    result += prev;
                    prev = -current;
                } else if (operator == '*') {
                    prev *= current;
                } else if (operator == '/') {
                    prev /= current;
                }

                operator = c;
                current = 0;
            }
        }

        return result + prev;
    }
}