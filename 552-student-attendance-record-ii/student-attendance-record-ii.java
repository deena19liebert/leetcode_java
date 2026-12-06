class Solution {
    private static final int MOD = 1_000_000_007;

    public int checkRecord(int n) {
        long noAbsent0Late = 1;
        long noAbsent1Late = 0;
        long noAbsent2Late = 0;

        long oneAbsent0Late = 0;
        long oneAbsent1Late = 0;
        long oneAbsent2Late = 0;

        for (int day = 0; day < n; day++) {
            long nextNoAbsent0Late = (noAbsent0Late + noAbsent1Late + noAbsent2Late) % MOD;
            long nextNoAbsent1Late = noAbsent0Late;
            long nextNoAbsent2Late = noAbsent1Late;

            long nextOneAbsent0Late = (noAbsent0Late + noAbsent1Late + noAbsent2Late
                + oneAbsent0Late + oneAbsent1Late + oneAbsent2Late) % MOD;
            long nextOneAbsent1Late = oneAbsent0Late;
            long nextOneAbsent2Late = oneAbsent1Late;

            noAbsent0Late = nextNoAbsent0Late;
            noAbsent1Late = nextNoAbsent1Late;
            noAbsent2Late = nextNoAbsent2Late;

            oneAbsent0Late = nextOneAbsent0Late;
            oneAbsent1Late = nextOneAbsent1Late;
            oneAbsent2Late = nextOneAbsent2Late;
        }

        long result = (noAbsent0Late + noAbsent1Late + noAbsent2Late
            + oneAbsent0Late + oneAbsent1Late + oneAbsent2Late) % MOD;

        return (int) result;
    }
}