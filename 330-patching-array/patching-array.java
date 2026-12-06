class Solution {
    public int minPatches(int[] nums, int n) {
        long reachable = 1;
        int patches = 0;
        int index = 0;

        while (reachable <= n) {
            if (index < nums.length && nums[index] <= reachable) {
                reachable += nums[index++];
            } else {
                reachable += reachable;
                patches++;
            }
        }

        return patches;
    }
}