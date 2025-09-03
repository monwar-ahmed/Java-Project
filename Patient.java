import java.io.Serializable;

public class Patient implements Serializable 
{
    private int patientId;
    private String name;
    private int age;
    private String problem;

    public Patient(int patientId, String name, int age, String problem) 
    {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.problem = problem;
    }

    public int getPatientId() 
    { 
        return patientId; 
    }
    public String getName() 
    { 
        return name; 
    }
    public int getAge() 
    { 
        return age; 
    }
    public String getProblem() 
    { 
        return problem; 
    }

    public void setName(String name) 
    { 
        this.name = name; 
    }
    public void setAge(int age) 
    { 
        this.age = age; 
    }
    public void setProblem(String problem)
    {
        this.problem = problem; 
    }

    @Override
    public String toString() 
    {
        return patientId + " - " + name + " (" + age + " years, " + problem + ")";
    }
}