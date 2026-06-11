public class Student {

    private int id;
    private String name;
    private double grade;

    public Student(int id, String name, double grade) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (grade < 0) grade = 0;
        if (grade > 100) grade = 100;

        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            return;
        }

        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {

        if (grade < 0) grade = 0;
        if (grade > 100) grade = 100;

        this.grade = grade;
    }

    public String getLetterGrade() {

        if (grade >= 90) return "A";
        else if (grade >= 80) return "B";
        else if (grade >= 70) return "C";
        else if (grade >= 60) return "D";
        else return "F";
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + grade + " (" + getLetterGrade() + ")";
    }
}