import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientPanel extends JPanel 
{
    private PatientManager manager;
    private JTable table;
    private DefaultTableModel model;

    public PatientPanel() 
    {
        manager = new PatientManager();
        setLayout(new BorderLayout());

        model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Problem"}, 0);
        table = new JTable(model);
        loadTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel form = new JPanel(new GridLayout(6, 2));
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField problemField = new JTextField();
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("Patient ID:")); form.add(idField);
        form.add(new JLabel("Name:")); form.add(nameField);
        form.add(new JLabel("Age:")); form.add(ageField);
        form.add(new JLabel("Problem:")); form.add(problemField);
        form.add(addBtn); form.add(updateBtn);
        form.add(deleteBtn);

        add(form, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> 
        {
            Patient p = new Patient(Integer.parseInt(idField.getText()), nameField.getText(),
            Integer.parseInt(ageField.getText()), problemField.getText());
            manager.addPatient(p);
            loadTable();
        });

        updateBtn.addActionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                Patient p = new Patient(Integer.parseInt(idField.getText()), nameField.getText(),
                Integer.parseInt(ageField.getText()), problemField.getText());
                manager.updatePatient(row, p);
                loadTable();
            }
        });

        deleteBtn.addActionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                manager.deletePatient(row);
                loadTable();
            }
        });

        table.getSelectionModel().addListSelectionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                ageField.setText(model.getValueAt(row, 2).toString());
                problemField.setText(model.getValueAt(row, 3).toString());
            }
        });
    }

    private void loadTable() 
    {
        model.setRowCount(0);
        for (Patient p : manager.getPatients()) 
        {
            model.addRow(new Object[]{p.getPatientId(), p.getName(), p.getAge(), p.getProblem()});
        }
    }
}