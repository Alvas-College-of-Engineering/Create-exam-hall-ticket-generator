package frontend;

import backend.HallTicketService;
import backend.TicketData;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

    private StudentFormPanel studentPanel;
    private SubjectFormPanel subjectPanel;
    private TicketViewPanel  ticketPanel;
    private JTabbedPane      tabs;

    private final HallTicketService service = new HallTicketService();

    public MainFrame() {
        setTitle("Exam Hall Ticket Generator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(780, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(buildHeader(), BorderLayout.NORTH);
        add(buildTabs(),   BorderLayout.CENTER);
        add(buildFooter(), BorderLayout.SOUTH);
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 100, 200));
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel("Exam Hall Ticket Generator");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JLabel sub = new JLabel("Fill student details, add subjects, then generate.");
        sub.setFont(new Font("Arial", Font.PLAIN, 12));
        sub.setForeground(new Color(200, 220, 255));

        header.add(title, BorderLayout.WEST);
        header.add(sub,   BorderLayout.EAST);
        return header;
    }

    private JTabbedPane buildTabs() {
        tabs = new JTabbedPane();
        tabs.setFont(new Font("Arial", Font.BOLD, 13));

        studentPanel = new StudentFormPanel();
        subjectPanel = new SubjectFormPanel();
        ticketPanel  = new TicketViewPanel();

        tabs.addTab("1. Student & Exam Info", new ImageIcon(), studentPanel);
        tabs.addTab("2. Subjects",            new ImageIcon(), subjectPanel);
        tabs.addTab("3. Hall Ticket",         new ImageIcon(), ticketPanel);

        return tabs;
    }

    private JPanel buildFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 8));
        footer.setBackground(new Color(240, 243, 250));
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.LIGHT_GRAY));

        JButton clearBtn    = new JButton("Clear All");
        JButton generateBtn = new JButton("Generate Hall Ticket");

        styleButton(clearBtn,    new Color(150, 150, 150));
        styleButton(generateBtn, new Color(30, 130, 76));

        clearBtn.addActionListener(e -> clearAll());
        generateBtn.addActionListener(e -> generate());

        footer.add(clearBtn);
        footer.add(generateBtn);
        return footer;
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(200, 35));
    }

    private void generate() {
        try {
            TicketData data = new TicketData();
            data.name         = studentPanel.getName();
            data.rollNumber   = studentPanel.getRoll();
            data.branch       = studentPanel.getBranch();
            data.dob          = studentPanel.getDob();
            data.examTitle    = studentPanel.getExamTitle();
            data.academicYear = studentPanel.getAcademicYear();
            data.venue        = studentPanel.getVenue();

            String semStr = studentPanel.getSemester();
            if (semStr.isEmpty()) throw new IllegalArgumentException("Semester is required.");
            data.semester = Integer.parseInt(semStr);

            List<TicketData.SubjectData> subjects = subjectPanel.getSubjects();
            data.subjects = subjects;

            String ticket = service.generateTicket(data);
            ticketPanel.setTicket(ticket);
            tabs.setSelectedIndex(2);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Semester must be a valid number.",
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Validation Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void clearAll() {
        studentPanel.clearAll();
        subjectPanel.clearAll();
        ticketPanel.setTicket("");
        tabs.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
            catch (Exception ignored) {}
            new MainFrame().setVisible(true);
        });
    }
}
