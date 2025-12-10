import java.util.ArrayList;

public class Student {
    private String name;
    private ArrayList<Subject> subjects;

    public Student(String name, ArrayList<Subject> subjects) {
        this.name = name;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Subject> getSubjects() {
        return subjects;
    }
}
