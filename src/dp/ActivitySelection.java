package dp;

import java.util.Arrays;

public class ActivitySelection {

    static class Activity {

        int start;
        int finish;

        Activity(int start, int finish) {

            this.start = start;
            this.finish = finish;
        }
    }

    public void selectActivities(int[] start,
                                 int[] finish) {

        int n = start.length;

        Activity[] activities =
                new Activity[n];

        for (int i = 0; i < n; i++) {

            activities[i] =
                    new Activity(
                            start[i],
                            finish[i]
                    );
        }

        Arrays.sort(
                activities,
                (a, b) ->
                        Integer.compare(
                                a.finish,
                                b.finish
                        )
        );

        System.out.println(
                "\n===== SELECTED ACTIVITIES ====="
        );

        int lastFinish =
                activities[0].finish;

        System.out.println(
                "(" +
                        activities[0].start +
                        "," +
                        activities[0].finish +
                        ")"
        );

        for (int i = 1;
             i < n;
             i++) {

            if (activities[i].start
                    >= lastFinish) {

                System.out.println(
                        "(" +
                                activities[i].start +
                                "," +
                                activities[i].finish +
                                ")"
                );

                lastFinish =
                        activities[i].finish;
            }
        }
    }
}