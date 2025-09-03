import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AppointmentPanel extends JPanel 
{
    private AppointmentManager manager;
    private DoctorManager doctorManager;
    private PatientManager patientManager;

    private JTable table;
    private DefaultTableModel model;

    private JTextField idField;
    private JComboBox<Doctor> doctorBox;
    private JComboBox<Patient> patientBox;
    private JTextField dateField;
    private JComboBox<String> statusBox;

    public AppointmentPanel() 
    {
        manager = new AppointmentManager();
        doctorManager = new DoctorManager();
        patientManager = new PatientManager();

        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Doctor", "Patient", "Date", "Status"}, 0);
        table = new JTable(model);
        loadTable();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(7, 2));
        idField = new JTextField();
        doctorBox = new JComboBox<>(doctorManager.getDoctors().toArray(new Doctor[0]));
        patientBox = new JComboBox<>(patientManager.getPatients().toArray(new Patient[0]));
        dateField = new JTextField("YYYY-MM-DD");
        statusBox = new JComboBox<>(new String[]{"Scheduled", "Completed"});
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("Appointment ID:")); form.add(idField);
        form.add(new JLabel("Doctor:")); form.add(doctorBox);
        form.add(new JLabel("Patient:")); form.add(patientBox);
        form.add(new JLabel("Date:")); form.add(dateField);
        form.add(new JLabel("Status:")); form.add(statusBox);
        form.add(addBtn); form.add(updateBtn);
        form.add(new JLabel()); form.add(deleteBtn);

        add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> 
        {
            try 
            {
                String idText = idField.getText().trim();
                if (idText.isEmpty()) 
                {
                    JOptionPane.showMessageDialog(this, "Appointment ID cannot be empty.");
                    return;
                }

                int id = Integer.parseInt(idText);
                Doctor doctor = (Doctor) doctorBox.getSelectedItem();
                Patient patient = (Patient) patientBox.getSelectedItem();
                String date = dateField.getText().trim();
                String status = (String) statusBox.getSelectedItem();

                if (doctor == null || patient == null || date.isEmpty() || status == null) 
                {
                    JOptionPane.showMessageDialog(this, "Please fill all fields correctly.");
                    return;
                }

                Appointment appt = new Appointment(id, doctor, patient, date, status);
                manager.addAppointment(appt);
                loadTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Appointment ID must be a valid number.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        updateBtn.addActionListener(e -> 
        {
            try 
            {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an appointment to update.");
                    return;
                }

                String idText = idField.getText().trim();
                if (idText.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Appointment ID cannot be empty.");
                    return;
                }

                int id = Integer.parseInt(idText);
                Doctor doctor = (Doctor) doctorBox.getSelectedItem();
                Patient patient = (Patient) patientBox.getSelectedItem();
                String date = dateField.getText().trim();
                String status = (String) statusBox.getSelectedItem();

                if (doctor == null || patient == null || date.isEmpty() || status == null) {
                    JOptionPane.showMessageDialog(this, "Please fill all fields correctly.");
                    return;
                }

                Appointment appt = new Appointment(id, doctor, patient, date, status);
                manager.updateAppointment(row, appt);
                loadTable();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Appointment ID must be a valid number.");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteBtn.addActionListener(e -> 
        {
            try 
            {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an appointment to delete.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this appointment?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    manager.deleteAppointment(row);
                    loadTable();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }

    private void loadTable() 
    {
        model.setRowCount(0);
        for (Appointment a : manager.getAppointments()) 
        {
            model.addRow(new Object[]{
                a.getAppointmentId(),
                a.getDoctor().toString(),
                a.getPatient().toString(),
                a.getDate(),
                a.getStatus()
            });
        }
    }
}

