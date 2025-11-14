import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.*;

public class StudentPanel extends JPanel {

    private JTextField nameField, idField, emailField;
    private JTable studentTable;
    private DefaultTableModel tableModel;
    private JButton addButton, updateButton, deleteButton, refreshButton;

    public StudentPanel() {
        setLayout(new BorderLayout());

        // --- Input Form Panel ---
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add/Edit Student Details"));

        nameField = new JTextField(20);
        idField = new JTextField(20);
        emailField = new JTextField(20);

        inputPanel.add(new JLabel("Student ID:"));
        inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(emailField);

        // --- Button Panel ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        addButton = new JButton("Add Student");
        updateButton = new JButton("Update Record");
        deleteButton = new JButton("Delete Record");
        refreshButton = new JButton("Refresh Table");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        // --- Table Display ---
        String[] columnNames = {"ID", "Name", "Email"};
        tableModel = new DefaultTableModel(columnNames, 0);
        studentTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(studentTable);
        
        // --- Layout Assembly ---
        JPanel controlsPanel = new JPanel(new BorderLayout());
        controlsPanel.add(inputPanel, BorderLayout.NORTH);
        controlsPanel.add(buttonPanel, BorderLayout.CENTER);
        
        add(controlsPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // --- Action Listeners ---
        addButton.addActionListener(this::addStudent);
        refreshButton.addActionListener(this::loadStudentData);
        deleteButton.addActionListener(this::deleteStudent);
        updateButton.addActionListener(this::updateStudent);

        // Load data on start
        loadStudentData(null);
    }

    // ... (Helper methods for actions and database interaction would go here)
    private void addStudent(ActionEvent e) {
        String id = idField.getText();
        String name = nameField.getText();
        String email = emailField.getText();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            DBUtil.addStudent(id, name, email);
            loadStudentData(null); // Refresh table
            // Clear fields
            idField.setText("");
            nameField.setText("");
            emailField.setText("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // ... (Other methods like deleteStudent, updateStudent, and the full loadStudentData implementation)

    private void loadStudentData(ActionEvent e) {
        // Clear existing data
        tableModel.setRowCount(0);
        try (Connection conn = DBUtil.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT student_id, name, email FROM students")) {

            while (rs.next()) {
                String id = rs.getString("student_id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                tableModel.addRow(new Object[]{id, name, email});
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
