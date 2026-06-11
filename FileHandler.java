import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class FileHandler {

    private static final String FILE_NAME = "students.txt";

    // ===== SAVE =====
    public void save(ArrayList<Student> students) {

        try (PrintWriter writer = new PrintWriter(new OutputStreamWriter(
                new FileOutputStream(FILE_NAME), "UTF-8"))) {

            for (Student s : students) {
                writer.println(s.getId() + "," + s.getName() + "," + s.getGrade());
            }

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // ===== LOAD =====
    public ArrayList<Student> load() {

        ArrayList<Student> students = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return students;
        }

        try (Scanner scanner = new Scanner(file, "UTF-8")) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                if (line.trim().isEmpty()) continue;

                String[] data = line.split(",");

                if (data.length != 3) continue; // safety check

                try {
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    double grade = Double.parseDouble(data[2].trim());

                    students.add(new Student(id, name, grade));

                } catch (Exception ignored) {
                    // skip corrupted line
                }
            }

        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        return students;
    }
}