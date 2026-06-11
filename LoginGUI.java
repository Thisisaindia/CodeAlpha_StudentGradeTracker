import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame {

    public ILoginGU() {

        setTitle("Login System");
        setSize(350, 220);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Fields
        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton resetBtn = new JButton("Reset");

        setLayout(new GridLayout(4, 2, 8, 8));

        add(new JLabel("Username"));
        add(userField);

        add(new JLabel("Password"));
        add(passField);

        add(resetBtn);
        add(loginBtn);

        // RESET BUTTON
        resetBtn.addActionListener(e -> {
            userField.setText("");
            passField.setText("");
        });

        // LOGIN ACTION
        loginBtn.addActionListener(e -> {

            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();

            // validation
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!");
                return;
            }

            // simple auth (demo purpose)
            if (user.equals("admin") && pass.equals("1234")) {

                JOptionPane.showMessageDialog(this, "Login Successful!");

                dispose(); // close login
                new StudentGUI(); // open dashboard

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginGUI::new);
    }
}