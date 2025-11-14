import javax.swing.*;
import java.awt.BorderLayout;

public class LMSFrame extends JFrame {

    private JTabbedPane tabbedPane;

    public LMSFrame() {
        // Set up the main frame properties
        setTitle("Learning Management System - Java Swing GUI");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the window

        // Initialize the tabbed pane
        tabbedPane = new JTabbedPane();

        // Add the functional panels to the tabbed pane
        // Note: The panels (StudentPanel, CoursePanel, GradePanel) need to be defined separately
        tabbedPane.addTab("Student Management", new StudentPanel());
        tabbedPane.addTab("Course Enrollment", new CoursePanel());
        tabbedPane.addTab("Grade Assignment", new GradePanel());

        // Add the tabbed pane to the frame
        add(tabbedPane, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Run the GUI on the Event Dispatch Thread (A Swing best practice)
        SwingUtilities.invokeLater(LMSFrame::new);
    }
}