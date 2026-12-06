class Solution {
    public boolean checkRecord(String s) {
        int absences = 0;
        int consecutiveLates = 0;

        for (char record : s.toCharArray()) {
            if (record == 'A') {
                absences++;

                if (absences >= 2) {
                    return false;
                }
            }

            if (record == 'L') {
                consecutiveLates++;

                if (consecutiveLates >= 3) {
                    return false;
                }
            } else {
                consecutiveLates = 0;
            }
        }

        return true;
    }
}