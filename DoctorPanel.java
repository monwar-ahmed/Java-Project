import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorPanel extends JPanel 
{
    private DoctorManager manager;
    private JTable table;
    private DefaultTableModel model;

    public DoctorPanel() 
    {
        manager = new DoctorManager();
        setLayout(new BorderLayout());
        //Data table 
        model = new DefaultTableModel(new String[]{"ID", "Name", "Specialization"}, 0);
        table = new JTable(model);
        loadTable();
        add(new JScrollPane(table), BorderLayout.CENTER);

        //Input form and button
        JPanel form = new JPanel(new GridLayout(5, 2));
        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField specField = new JTextField();
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        form.add(new JLabel("Doctor ID:")); form.add(idField);
        form.add(new JLabel("Name:")); form.add(nameField);
        form.add(new JLabel("Specialization:")); form.add(specField);
        form.add(addBtn); form.add(updateBtn);
        form.add(deleteBtn);

        add(form, BorderLayout.SOUTH);

        //Add doctor Button
        addBtn.addActionListener(e -> 
        {
            Doctor d = new Doctor(Integer.parseInt(idField.getText()), nameField.getText(), specField.getText());
            manager.addDoctor(d);
            loadTable();
        });

        //Update Button
        updateBtn.addActionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                Doctor d = new Doctor(Integer.parseInt(idField.getText()), nameField.getText(), specField.getText());
                manager.updateDoctor(row, d);
                loadTable();
            }
        });

        //Delete Button
        deleteBtn.addActionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                manager.deleteDoctor(row);
                loadTable();
            }
        });

        //Table Selection Event
        table.getSelectionModel().addListSelectionListener(e -> 
        {
            int row = table.getSelectedRow();
            if (row >= 0) 
            {
                idField.setText(model.getValueAt(row, 0).toString());
                nameField.setText(model.getValueAt(row, 1).toString());
                specField.setText(model.getValueAt(row, 2).toString());
            }
        });
    }

    private void loadTable() 
    {
        model.setRowCount(0);
        for (Doctor d : manager.getDoctors()) 
        {
            model.addRow(new Object[]{d.getDoctorId(), d.getName(), d.getSpecialization()});
        }
    }
}