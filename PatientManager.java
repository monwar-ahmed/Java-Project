import java.util.ArrayList;

public class PatientManager 
{
    private ArrayList<Patient> patients;
    private final String filename = "patients.dat";

    public PatientManager() 
    { 
        patients = DataHandler.loadData(filename); 
    }

    public void addPatient(Patient p) 
    { 
        patients.add(p); save(); 
    }
    public void updatePatient(int index, Patient p) 
    { 
        patients.set(index, p); save(); 
    }
    public void deletePatient(int index) 
    { 
        patients.remove(index); save(); 
    }
    public ArrayList<Patient> getPatients() 
    { 
        return patients; 
    }

    private void save() 
    { 
        DataHandler.saveData(patients, filename); 
    }
}