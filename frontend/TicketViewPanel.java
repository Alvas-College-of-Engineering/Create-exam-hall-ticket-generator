package frontend;

import javax.swing.*;
import java.awt.*;

public class TicketViewPanel extends JPanel {

    private JTextArea ticketArea;

    public TicketViewPanel() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Generated Hall Ticket", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(new Color(30, 100, 200));
        add(title, BorderLayout.NORTH);

        ticketArea = new JTextArea();
        ticketArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        ticketArea.setEditable(false);
        ticketArea.setBackground(new Color(245, 248, 255));
        ticketArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(new JScrollPane(ticketArea), BorderLayout.CENTER);

        JButton printBtn = new JButton("Print / Save as Text");
        styleButton(printBtn, new Color(30, 100, 200));
        printBtn.addActionListener(e -> printTicket());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(printBtn);
        add(bottom, BorderLayout.SOUTH);
    }

    public void setTicket(String text) {
        ticketArea.setText(text);
        ticketArea.setCaretPosition(0);
    }

    private void styleButton(JButton btn, Color bg) {
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
    }

    private void printTicket() {
        try {
            ticketArea.print();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Print failed: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
