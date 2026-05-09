package frontend;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class StudentFormPanel extends JPanel {

    private JTextField nameField, rollField, branchField, semField, dobField;
    private JTextField examTitleField, academicYearField, venueField;

    public StudentFormPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(buildStudentPanel(), BorderLayout.NORTH);
        add(buildExamPanel(), BorderLayout.CENTER);
    }

    private JPanel buildStudentPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Student Details",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13), new Color(30, 100, 200)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        nameField        = addRow(p, gc, 0, "Student Name:");
        rollField        = addRow(p, gc, 1, "Roll Number:");
        branchField      = addRow(p, gc, 2, "Branch:");
        semField         = addRow(p, gc, 3, "Semester:");
        dobField         = addRow(p, gc, 4, "Date of Birth (DD/MM/YYYY):");

        return p;
    }

    private JPanel buildExamPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Exam Details",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13), new Color(30, 100, 200)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        examTitleField   = addRow(p, gc, 0, "Exam Title:");
        academicYearField = addRow(p, gc, 1, "Academic Year:");
        venueField       = addRow(p, gc, 2, "Exam Venue:");

        return p;
    }

    private JTextField addRow(JPanel panel, GridBagConstraints gc, int row, String label) {
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0.3;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(lbl, gc);

        gc.gridx = 1; gc.weightx = 0.7;
        JTextField field = new JTextField(20);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(field, gc);
        return field;
    }

    public String getName()          { return nameField.getText().trim(); }
    public String getRoll()          { return rollField.getText().trim(); }
    public String getBranch()        { return branchField.getText().trim(); }
    public String getSemester()      { return semField.getText().trim(); }
    public String getDob()           { return dobField.getText().trim(); }
    public String getExamTitle()     { return examTitleField.getText().trim(); }
    public String getAcademicYear()  { return academicYearField.getText().trim(); }
    public String getVenue()         { return venueField.getText().trim(); }

    public void clearAll() {
        nameField.setText(""); rollField.setText(""); branchField.setText("");
        semField.setText(""); dobField.setText("");
        examTitleField.setText(""); academicYearField.setText(""); venueField.setText("");
    }
}
