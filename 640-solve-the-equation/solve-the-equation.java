class Solution {
    public String solveEquation(String equation) {
        String[] sides = equation.split("=");
        int[] left = parse(sides[0]);
        int[] right = parse(sides[1]);

        int xCoefficient = left[0] - right[0];
        int constant = right[1] - left[1];

        if (xCoefficient == 0) {
            return constant == 0 ? "Infinite solutions" : "No solution";
        }

        return "x=" + constant / xCoefficient;
    }

    private int[] parse(String expression) {
        int xCoefficient = 0;
        int constant = 0;

        for (String term : expression.replace("-", "+-").split("\\+")) {
            if (term.isEmpty()) {
                continue;
            }

            if (term.endsWith("x")) {
                String coefficient = term.substring(0, term.length() - 1);
                xCoefficient += coefficient.isEmpty() || coefficient.equals("+") ? 1
                    : coefficient.equals("-") ? -1
                    : Integer.parseInt(coefficient);
            } else {
                constant += Integer.parseInt(term);
            }
        }

        return new int[]{xCoefficient, constant};
    }
}