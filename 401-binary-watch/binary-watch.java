import java.util.*;

class Solution {

    public List<String> readBinaryWatch(int turnedOn) {

        List<String> result = new ArrayList<>();

        dfs(turnedOn, 0, 0, 0, result);

        return result;
    }

    private void dfs(int remaining,
                     int index,
                     int hour,
                     int minute,
                     List<String> result) {

        if (hour > 11 || minute > 59) {
            return;
        }

        if (remaining == 0) {

            result.add(hour + ":" +
                    (minute < 10 ? "0" + minute : minute));

            return;
        }

        for (int i = index; i < 10; i++) {

            if (i < 4) {
                dfs(remaining - 1,
                    i + 1,
                    hour + (1 << i),
                    minute,
                    result);
            } else {
                dfs(remaining - 1,
                    i + 1,
                    hour,
                    minute + (1 << (i - 4)),
                    result);
            }
        }
    }
}