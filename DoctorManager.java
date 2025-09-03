import java.util.ArrayList;

public class DoctorManager 
{
    private ArrayList<Doctor> doctors;
    private final String filename = "doctors.dat";

    public DoctorManager() 
    { 
        doctors = DataHandler.loadData(filename); 
    }

    public void addDoctor(Doctor d) 
    { 
        doctors.add(d); save(); 
    }
    public void updateDoctor(int index, Doctor d) 
    { 
        doctors.set(index, d); save(); 
    }
    public void deleteDoctor(int index) 
    { 
        doctors.remove(index); save(); 
    }
    public ArrayList<Doctor> getDoctors() 
    { 
        return doctors; 
    }

    private void save() 
    { 
        DataHandler.saveData(doctors, filename); 
    }
}