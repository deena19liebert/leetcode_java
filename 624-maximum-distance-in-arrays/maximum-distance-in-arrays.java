class Solution {
    public int maxDistance(List<List<Integer>> arrays) {
        int minimum = arrays.get(0).get(0);
        int maximum = arrays.get(0).get(arrays.get(0).size() - 1);
        int result = 0;

        for (int i = 1; i < arrays.size(); i++) {
            List<Integer> array = arrays.get(i);
            int currentMinimum = array.get(0);
            int currentMaximum = array.get(array.size() - 1);

            result = Math.max(result, Math.abs(currentMaximum - minimum));
            result = Math.max(result, Math.abs(maximum - currentMinimum));

            minimum = Math.min(minimum, currentMinimum);
            maximum = Math.max(maximum, currentMaximum);
        }

        return result;
    }
}