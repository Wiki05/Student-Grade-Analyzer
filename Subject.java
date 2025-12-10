public class Subject {
    private String subjectName;
    private int mark;

    public Subject(String subjectName, int mark) {
        this.subjectName = subjectName;
        this.mark = mark;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public int getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return subjectName + " - " + mark;
    }
}
