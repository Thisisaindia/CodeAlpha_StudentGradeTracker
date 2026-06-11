import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class studentManager {

    private ArrayList<Student> students = new ArrayList<>();
    private FileHandler fileHandler = new FileHandler();

    // ===== LOAD DATA =====
    public void loadData() {
        students = fileHandler.load();
    }

    // ===== SAVE DATA =====
    public void saveData() {
        fileHandler.save(students);
    }

    // ===== GET ALL STUDENTS =====
    public ArrayList<Student> getStudents() {
        return students;
    }

    // ===== ADD STUDENT =====
    public boolean addStudent(Student student) {

        if (student == null) return false;

        if (searchStudent(student.getId()) != null) {
            return false; // duplicate ID
        }

        students.add(student);
        saveData();
        return true;
    }

    // ===== SEARCH STUDENT =====
    public Student searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    // ===== UPDATE STUDENT =====
    public boolean updateStudent(int id, double newGrade) {

        Student student = searchStudent(id);

        if (student != null) {
            student.setGrade(newGrade);
            saveData();
            return true;
        }

        return false;
    }

    // ===== DELETE STUDENT =====
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {
            students.remove(student);
            saveData();
            return true;
        }

        return false;
    }

    // ===== ANALYTICS =====

    public double getAverage() {
        return students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .orElse(0);
    }

    public Student getHighestStudent() {
        return students.stream()
                .max(Comparator.comparingDouble(Student::getGrade))
                .orElse(null);
    }

    public Student getLowestStudent() {
        return students.stream()
                .min(Comparator.comparingDouble(Student::getGrade))
                .orElse(null);
    }

    public int getTotalStudents() {
        return students.size();
    }

    public long getPassCount() {
        return students.stream()
                .filter(s -> s.getGrade() >= 40)
                .count();
    }

    public long getFailCount() {
        return students.stream()
                .filter(s -> s.getGrade() < 40)
                .count();
    }

    // ===== SORTING =====

    public void sortByHighestMarks() {
        students.sort(Comparator.comparingDouble(Student::getGrade).reversed());
    }

    public void sortByLowestMarks() {
        students.sort(Comparator.comparingDouble(Student::getGrade));
    }

    public void sortByName() {
        students.sort(Comparator.comparing(Student::getName));
    }
}