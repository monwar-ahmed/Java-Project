import java.util.ArrayList;

public class AppointmentManager 
{
    private ArrayList<Appointment> appointments;
    private final String filename = "appointments.dat";

    public AppointmentManager() 
    { 
        appointments = DataHandler.loadData(filename); 
    }

    public void addAppointment(Appointment a) 
    { 
        appointments.add(a); save(); 
    }
    public void updateAppointment(int index, Appointment a) 
    { 
        appointments.set(index, a); save(); 
    }
    public void deleteAppointment(int index) 
    { 
        appointments.remove(index); save(); 
    }
    public ArrayList<Appointment> getAppointments() 
    { 
        return appointments; 
    }

    private void save() 
    { 
        DataHandler.saveData(appointments, filename); 
    }
}