import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame 
{
    public MainFrame() 
    {
        setTitle("Hospital Appointment System");

        // Make fullscreen
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Background color
        getContentPane().setBackground(new Color(230, 245, 255));
        setLayout(new BorderLayout());

        // Header with large text
        JLabel titleLabel = new JLabel("Hospital Appointment System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(new Color(0, 70, 140));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(titleLabel, BorderLayout.NORTH);

        // Tabs with custom background
        JTabbedPane tabs = new JTabbedPane(JTabbedPane.TOP);
        tabs.setFont(new Font("Arial", Font.BOLD, 20));
        tabs.setBackground(new Color(200, 220, 255));
        tabs.setForeground(Color.DARK_GRAY);

        // Attach your separate panels
        tabs.add("Doctors", new DoctorPanel());
        tabs.add("Patients", new PatientPanel());
        tabs.add("Appointments", new AppointmentPanel());

        add(tabs, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
