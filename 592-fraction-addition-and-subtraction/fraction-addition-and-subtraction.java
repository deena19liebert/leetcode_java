class Solution {
    public String fractionAddition(String expression) {
        int numerator = 0;
        int denominator = 1;
        int index = 0;
        int sign = 1;

        while (index < expression.length()) {
            if (expression.charAt(index) == '+') {
                sign = 1;
                index++;
            } else if (expression.charAt(index) == '-') {
                sign = -1;
                index++;
            }

            int currentNumerator = 0;

            while (index < expression.length() && Character.isDigit(expression.charAt(index))) {
                currentNumerator = currentNumerator * 10 + (expression.charAt(index++) - '0');
            }

            index++;

            int currentDenominator = 0;

            while (index < expression.length() && Character.isDigit(expression.charAt(index))) {
                currentDenominator = currentDenominator * 10 + (expression.charAt(index++) - '0');
            }

            numerator = numerator * currentDenominator + sign * currentNumerator * denominator;
            denominator *= currentDenominator;

            int divisor = gcd(Math.abs(numerator), denominator);
            numerator /= divisor;
            denominator /= divisor;
        }

        return numerator + "/" + denominator;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temporary = a % b;
            a = b;
            b = temporary;
        }

        return a == 0 ? 1 : a;
    }
}