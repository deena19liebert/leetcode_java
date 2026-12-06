import java.util.*;

class Solution {
    private static final double EPSILON = 1e-6;

    public boolean judgePoint24(int[] cards) {
        List<Double> numbers = new ArrayList<>();

        for (int card : cards) {
            numbers.add((double) card);
        }

        return solve(numbers);
    }

    private boolean solve(List<Double> numbers) {
        if (numbers.size() == 1) {
            return Math.abs(numbers.get(0) - 24.0) < EPSILON;
        }

        for (int i = 0; i < numbers.size(); i++) {
            for (int j = 0; j < numbers.size(); j++) {
                if (i == j) {
                    continue;
                }

                List<Double> next = new ArrayList<>();

                for (int index = 0; index < numbers.size(); index++) {
                    if (index != i && index != j) {
                        next.add(numbers.get(index));
                    }
                }

                double first = numbers.get(i);
                double second = numbers.get(j);

                double[] operations = {
                    first + second,
                    first - second,
                    first * second
                };

                for (double value : operations) {
                    next.add(value);

                    if (solve(next)) {
                        return true;
                    }

                    next.remove(next.size() - 1);
                }

                if (Math.abs(second) > EPSILON) {
                    next.add(first / second);

                    if (solve(next)) {
                        return true;
                    }

                    next.remove(next.size() - 1);
                }
            }
        }

        return false;
    }
}