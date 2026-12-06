class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        int[] first = parse(num1);
        int[] second = parse(num2);

        int real = first[0] * second[0] - first[1] * second[1];
        int imaginary = first[0] * second[1] + first[1] * second[0];

        return real + "+" + imaginary + "i";
    }

    private int[] parse(String number) {
        String[] parts = number.substring(0, number.length() - 1).split("\\+");
        return new int[] {Integer.parseInt(parts[0]), Integer.parseInt(parts[1])};
    }
}