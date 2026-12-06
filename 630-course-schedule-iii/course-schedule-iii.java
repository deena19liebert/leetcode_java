import java.util.*;

class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses, (a, b) -> Integer.compare(a[1], b[1]));
        PriorityQueue<Integer> durations = new PriorityQueue<>(Collections.reverseOrder());
        int time = 0;

        for (int[] course : courses) {
            int duration = course[0];
            int lastDay = course[1];

            if (time + duration <= lastDay) {
                durations.offer(duration);
                time += duration;
            } else if (!durations.isEmpty() && durations.peek() > duration) {
                time += duration - durations.poll();
                durations.offer(duration);
            }
        }

        return durations.size();
    }
}