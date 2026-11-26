import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

class Student {
    private String name;
    private String prn;
    private String email;
    private String mobile;
    private String department;

    public Student(String name, String prn, String email, String mobile, String department) {
        this.name = name;
        this.prn = prn;
        this.email = email;
        this.mobile = mobile;
        this.department = department;
    }

    public String getName() { return name; }
    public String getPrn() { return prn; }
    public String getEmail() { return email; }
    public String getMobile() { return mobile; }
    public String getDepartment() { return department; }

    public void update(String name, String email, String mobile, String department) {
        this.name = name;
        this.email = email;
        this.mobile = mobile;
        this.department = department;
    }
}

public class StudentRegistrationSystem extends JFrame {
    private final JTextField nameField = new JTextField(18);
    private final JTextField prnField = new JTextField(18);
    private final JTextField emailField = new JTextField(18);
    private final JTextField mobileField = new JTextField(18);
    private final JComboBox<String> departmentBox = new JComboBox<>(
            new String[]{"Information Technology", "Computer Engineering",
                    "Artificial Intelligence", "Mechanical Engineering", "Civil Engineering"});
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Name", "PRN", "Email", "Mobile", "Department"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);
    private final List<Student> students = new ArrayList<>();

    public StudentRegistrationSystem() {
        setTitle("Student Registration System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(12, 12));

        JLabel heading = new JLabel("STUDENT REGISTRATION SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setForeground(new Color(35, 75, 130));
        heading.setBorder(BorderFactory.createEmptyBorder(18, 8, 10, 8));
        add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Student Details"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 10, 8, 10);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        addField(form, c, 0, "Student Name:", nameField);
        addField(form, c, 1, "PRN Number:", prnField);
        addField(form, c, 2, "Email ID:", emailField);
        addField(form, c, 3, "Mobile Number:", mobileField);
        addField(form, c, 4, "Department:", departmentBox);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        JButton addButton = new JButton("Register Student");
        JButton updateButton = new JButton("Update Selected");
        JButton deleteButton = new JButton("Delete Selected");
        JButton clearButton = new JButton("Clear");
        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        JPanel left = new JPanel(new BorderLayout(8, 8));
        left.setPreferredSize(new Dimension(360, 400));
        left.add(form, BorderLayout.CENTER);
        left.add(buttons, BorderLayout.SOUTH);

        table.setRowHeight(25);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registered Students"));

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(0, 12, 12, 12));
        center.add(left, BorderLayout.WEST);
        center.add(scrollPane, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        addButton.addActionListener(e -> registerStudent());
        updateButton.addActionListener(e -> updateStudent());
        deleteButton.addActionListener(e -> deleteStudent());
        clearButton.addActionListener(e -> clearFields());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) loadSelectedStudent();
        });
    }

    private void addField(JPanel panel, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        panel.add(new JLabel(label), c);
        c.gridx = 1; c.weightx = 1;
        panel.add(field, c);
    }

    private void registerStudent() {
        String name = nameField.getText().trim();
        String prn = prnField.getText().trim();
        String email = emailField.getText().trim();
        String mobile = mobileField.getText().trim();
        String department = (String) departmentBox.getSelectedItem();

        if (name.isEmpty() || prn.isEmpty() || email.isEmpty() || mobile.isEmpty()) {
            showMessage("Please fill in all fields.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            showMessage("Please enter a valid email address.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!mobile.matches("\\d{10}")) {
            showMessage("Mobile number must contain exactly 10 digits.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        for (Student student : students) {
            if (student.getPrn().equalsIgnoreCase(prn)) {
                showMessage("A student with this PRN is already registered.", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        Student student = new Student(name, prn, email, mobile, department);
        students.add(student);
        model.addRow(new Object[]{name, prn, email, mobile, department});
        clearFields();
        showMessage("Student registered successfully!", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showMessage("Please select a student from the table.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String mobile = mobileField.getText().trim();
        String department = (String) departmentBox.getSelectedItem();

        if (name.isEmpty() || email.isEmpty() || mobile.isEmpty()) {
            showMessage("Name, email and mobile fields cannot be empty.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$") || !mobile.matches("\\d{10}")) {
            showMessage("Enter a valid email and 10-digit mobile number.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        students.get(row).update(name, email, mobile, department);
        model.setValueAt(name, row, 0);
        model.setValueAt(email, row, 2);
        model.setValueAt(mobile, row, 3);
        model.setValueAt(department, row, 4);
        showMessage("Student details updated.", JOptionPane.INFORMATION_MESSAGE);
        clearFields();
        table.clearSelection();
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showMessage("Please select a student to delete.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this, "Delete selected student?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            students.remove(row);
            model.removeRow(row);
            clearFields();
        }
    }

    private void loadSelectedStudent() {
        int row = table.getSelectedRow();
        if (row >= 0 && row < students.size()) {
            Student s = students.get(row);
            nameField.setText(s.getName());
            prnField.setText(s.getPrn());
            prnField.setEditable(false);
            emailField.setText(s.getEmail());
            mobileField.setText(s.getMobile());
            departmentBox.setSelectedItem(s.getDepartment());
        }
    }

    private void clearFields() {
        nameField.setText("");
        prnField.setText("");
        prnField.setEditable(true);
        emailField.setText("");
        mobileField.setText("");
        departmentBox.setSelectedIndex(0);
        table.clearSelection();
    }

    private void showMessage(String message, int type) {
        JOptionPane.showMessageDialog(this, message, "Student Registration", type);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistrationSystem().setVisible(true));
    }
}
