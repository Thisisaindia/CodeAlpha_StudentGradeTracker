import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class StudentGUI extends JFrame {

    private JTextField idField, nameField, gradeField, searchField;
    private JTable table;
    private DefaultTableModel model;

    private JLabel totalLabel, avgLabel, highestLabel, lowestLabel;

    private final String FILE_NAME = "students.txt";

    public StudentGUI() {

        setTitle("Student Management Dashboard");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("STUDENT MANAGEMENT DASHBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        // LEFT PANEL
        JPanel leftPanel = new JPanel(new GridLayout(12, 1, 8, 8));
        leftPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        gradeField = new JTextField();
        searchField = new JTextField();

        JButton addBtn = new JButton("Add Student");
        JButton updateBtn = new JButton("Update Student");
        JButton deleteBtn = new JButton("Delete Student");
        JButton resetBtn = new JButton("Reset Fields");

        leftPanel.add(new JLabel("ID"));
        leftPanel.add(idField);
        leftPanel.add(new JLabel("Name"));
        leftPanel.add(nameField);
        leftPanel.add(new JLabel("Grade"));
        leftPanel.add(gradeField);

        leftPanel.add(addBtn);
        leftPanel.add(updateBtn);
        leftPanel.add(deleteBtn);
        leftPanel.add(resetBtn);

        leftPanel.add(new JLabel("Search"));
        leftPanel.add(searchField);

        // TABLE
        String[] cols = {"ID", "Name", "Grade", "Letter"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);

        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);

        // DASHBOARD
        JPanel rightPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        rightPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        totalLabel = new JLabel();
        avgLabel = new JLabel();
        highestLabel = new JLabel();
        lowestLabel = new JLabel();

        rightPanel.add(new JLabel("📊 DASHBOARD"));
        rightPanel.add(totalLabel);
        rightPanel.add(avgLabel);
        rightPanel.add(highestLabel);
        rightPanel.add(lowestLabel);

        // EVENTS
        addBtn.addActionListener(e -> addStudent());
        updateBtn.addActionListener(e -> updateStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        resetBtn.addActionListener(e -> clearFields());

        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filter(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { filter(); }

            private void filter() {

                String text = searchField.getText().toLowerCase();

                for (int i = 0; i < table.getRowCount(); i++) {

                    String id = table.getValueAt(i, 0).toString().toLowerCase();
                    String name = table.getValueAt(i, 1).toString().toLowerCase();

                    if (id.contains(text) || name.contains(text)) {
                        table.setRowSelectionInterval(i, i);
                        table.scrollRectToVisible(table.getCellRect(i, 0, true));
                        return;
                    }
                }
            }
        });

        loadFromFile();
        updateDashboard();

        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(leftPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
        add(rightPanel, BorderLayout.EAST);

        setVisible(true);
    }

    // ADD
    private void addStudent() {

        try {

            if (idField.getText().isEmpty() ||
                    nameField.getText().isEmpty() ||
                    gradeField.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields!");
                return;
            }

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            double grade = Double.parseDouble(gradeField.getText());

            for (int i = 0; i < model.getRowCount(); i++) {
                if (model.getValueAt(i, 0).toString().equals(String.valueOf(id))) {
                    JOptionPane.showMessageDialog(this, "ID already exists!");
                    return;
                }
            }

            model.addRow(new Object[]{id, name, grade, getLetter(grade)});
            saveToFile();
            updateDashboard();
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    // UPDATE
    private void updateStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student first!");
            return;
        }

        try {

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            double grade = Double.parseDouble(gradeField.getText());

            model.setValueAt(id, row, 0);
            model.setValueAt(name, row, 1);
            model.setValueAt(grade, row, 2);
            model.setValueAt(getLetter(grade), row, 3);

            saveToFile();
            updateDashboard();

            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid Input!");
        }
    }

    // DELETE
    private void deleteStudent() {

        int row = table.getSelectedRow();

        if (row != -1) {
            model.removeRow(row);
            saveToFile();
            updateDashboard();
            clearFields();
        }
    }

    // DASHBOARD
    private void updateDashboard() {

        int rows = model.getRowCount();

        double total = 0, max = 0, min = 100;

        if (rows == 0) {
            totalLabel.setText("Total: 0");
            avgLabel.setText("Average: 0");
            highestLabel.setText("Highest: 0");
            lowestLabel.setText("Lowest: 0");
            return;
        }

        for (int i = 0; i < rows; i++) {

            double g = Double.parseDouble(model.getValueAt(i, 2).toString());

            total += g;

            if (g > max) max = g;
            if (g < min) min = g;
        }

        totalLabel.setText("Total: " + rows);
        avgLabel.setText("Average: " + (total / rows));
        highestLabel.setText("Highest: " + max);
        lowestLabel.setText("Lowest: " + min);
    }

    // LETTER GRADE
    private String getLetter(double g) {
        if (g >= 90) return "A";
        else if (g >= 80) return "B";
        else if (g >= 70) return "C";
        else if (g >= 60) return "D";
        else return "F";
    }

    // SAVE
    private void saveToFile() {

        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (int i = 0; i < model.getRowCount(); i++) {
                pw.println(model.getValueAt(i, 0) + "," +
                        model.getValueAt(i, 1) + "," +
                        model.getValueAt(i, 2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOAD
    private void loadFromFile() {

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                double g = Double.parseDouble(d[2]);

                model.addRow(new Object[]{
                        Integer.parseInt(d[0]),
                        d[1],
                        g,
                        getLetter(g)
                });
            }

        } catch (Exception ignored) {}
    }

    // CLEAR
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        gradeField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentGUI::new);
    }
}