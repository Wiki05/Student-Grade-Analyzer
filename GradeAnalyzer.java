import java.util.ArrayList;

public class GradeAnalyzer {

    public static int getTotal(ArrayList<Subject> subjects) {
        int total = 0;
        for (Subject s : subjects) {
            total += s.getMark();
        }
        return total;
    }

    public static double getAverage(ArrayList<Subject> subjects) {
        return (double) getTotal(subjects) / subjects.size();
    }

    public static int getHighest(ArrayList<Subject> subjects) {
        int max = subjects.get(0).getMark();
        for (Subject s : subjects) {
            if (s.getMark() > max)
                max = s.getMark();
        }
        return max;
    }

    public static int getLowest(ArrayList<Subject> subjects) {
        int min = subjects.get(0).getMark();
        for (Subject s : subjects) {
            if (s.getMark() < min)
                min = s.getMark();
        }
        return min;
    }

    public static String getGrade(double avg) {
        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "Fail";
    }
}
