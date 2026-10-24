package leetcode.MathTut;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CountDaysSpentTogether {

    public static void main(String[] args) {

        CountDaysSpentTogether obj = new CountDaysSpentTogether();

        String arriveAlice = "08-15", leaveAlice = "08-18", arriveBob = "08-16", leaveBob = "08-19";
        int res = obj.countDaysTogether(arriveAlice, leaveAlice, arriveBob, leaveBob);
        System.out.println(res);
    }

    public int countDaysTogether(String arriveAlice, String leaveAlice, String arriveBob, String leaveBob) {

        int a1 = dayOfYear(arriveAlice);
        int a2 = dayOfYear(leaveAlice);

        int b1 = dayOfYear(arriveBob);
        int b2 = dayOfYear(leaveBob);

        int start = Math.max(a1, b1);
        int end = Math.min(a2, b2);

        if (start > end) {
            return 0;
        }

        return end - start + 1;
    }


    private int dayOfYear(String date) {

        int month = Integer.parseInt(date.substring(0, 2));
        int day = Integer.parseInt(date.substring(3, 5));

        int daysBeforeMonth = switch (month) {
            case 1 -> 0;
            case 2 -> 31;
            case 3 -> 31 + 28;
            case 4 -> 31 + 28 + 31;
            case 5 -> 31 + 28 + 31 + 30;
            case 6 -> 31 + 28 + 31 + 30 + 31;
            case 7 -> 31 + 28 + 31 + 30 + 31 + 30;
            case 8 -> 31 + 28 + 31 + 30 + 31 + 30 + 31;
            case 9 -> 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31;
            case 10 -> 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30;
            case 11 -> 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31;
            case 12 -> 31 + 28 + 31 + 30 + 31 + 30 + 31 + 31 + 30 + 31 + 30;
            default -> throw new IllegalArgumentException("Invalid month");
        };
        return daysBeforeMonth + day;
    }


}
