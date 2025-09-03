import java.io.Serializable;

public class Appointment implements Serializable 
{
    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String date;
    private String status;

    public Appointment(int appointmentId, Doctor doctor, Patient patient, String date, String status) 
    {
        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
        this.status = status;
    }

    public int getAppointmentId() 
    { 
        return appointmentId; 
    }
    public Doctor getDoctor() 
    { 
        return doctor; 
    }
    public Patient getPatient() 
    { 
        return patient; 
    }
    public String getDate() 
    { 
        return date; 
    }
    public String getStatus() 
    { 
        return status; 
    }

    public void setDate(String date) 
    { 
        this.date = date; 
    }
    public void setStatus(String status) 
    { 
        this.status = status; 
    }

    @Override
    public String toString() 
    {
        return "Appt#" + appointmentId + " | " + doctor.getName() + " with " + patient.getName() + " on " + date + " [" + status + "]";
    }
}