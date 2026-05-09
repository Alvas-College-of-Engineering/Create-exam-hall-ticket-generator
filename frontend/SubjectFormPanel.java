package frontend;

import backend.TicketData;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectFormPanel extends JPanel {

    private JTextField codeField, nameField, dateField, timeField, hallField;
    private DefaultTableModel tableModel;
    private JTable table;

    private static final String[] COLUMNS = {"Code", "Subject Name", "Date", "Time", "Hall No."};

    public SubjectFormPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        add(buildInputPanel(), BorderLayout.NORTH);
        add(buildTablePanel(), BorderLayout.CENTER);
    }

    private JPanel buildInputPanel() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Add Subject",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13), new Color(30, 100, 200)));

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(6, 8, 6, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        codeField = addRow(p, gc, 0, "Subject Code:");
        nameField = addRow(p, gc, 1, "Subject Name:");
        dateField = addRow(p, gc, 2, "Exam Date (DD/MM/YYYY):");
        timeField = addRow(p, gc, 3, "Exam Time (e.g. 10:00AM):");
        hallField = addRow(p, gc, 4, "Hall Number:");

        // Buttons
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        JButton addBtn = new JButton("Add Subject");
        JButton removeBtn = new JButton("Remove Selected");

        styleButton(addBtn, new Color(30, 130, 76));
        styleButton(removeBtn, new Color(192, 57, 43));

        addBtn.addActionListener(e -> addSubject());
        removeBtn.addActionListener(e -> removeSelected());

        btnPanel.add(addBtn);
        btnPanel.add(removeBtn);

        gc.gridx = 0; gc.gridy = 5; gc.gridwidth = 2;
        p.add(btnPanel, gc);

        return p;
    }

    private JPanel buildTablePanel() {
        tableModel = new DefaultTableModel(COLUMNS, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Monospaced", Font.PLAIN, 12));
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "Subjects Added",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13), new Color(30, 100, 200)));
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        return p;
    }

    private JTextField addRow(JPanel panel, GridBagConstraints gc, int row, String label) {
        gc.gridx = 0; gc.gridy = row; gc.weightx = 0.35; gc.gridwidth = 1;
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(lbl, gc);

        gc.gridx = 1; gc.weightx = 0.65;
        JTextField field = new JTextField(18);
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(field, gc);
        return field;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private void addSubject() {
        String code = codeField.getText().trim();
        String name = nameField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String hall = hallField.getText().trim();

        if (code.isEmpty() || name.isEmpty() || date.isEmpty() || time.isEmpty() || hall.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all subject fields.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try { Integer.parseInt(hall); } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Hall Number must be a number.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        tableModel.addRow(new Object[]{code, name, date, time, hall});
        codeField.setText(""); nameField.setText(""); dateField.setText("");
        timeField.setText(""); hallField.setText("");
    }

    private void removeSelected() {
        int row = table.getSelectedRow();
        if (row >= 0) tableModel.removeRow(row);
    }

    public List<TicketData.SubjectData> getSubjects() {
        List<TicketData.SubjectData> list = new ArrayList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            list.add(new TicketData.SubjectData(
                    (String) tableModel.getValueAt(i, 0),
                    (String) tableModel.getValueAt(i, 1),
                    (String) tableModel.getValueAt(i, 2),
                    (String) tableModel.getValueAt(i, 3),
                    Integer.parseInt((String) tableModel.getValueAt(i, 4))
            ));
        }
        return list;
    }

    public void clearAll() {
        tableModel.setRowCount(0);
        codeField.setText(""); nameField.setText(""); dateField.setText("");
        timeField.setText(""); hallField.setText("");
    }
}
