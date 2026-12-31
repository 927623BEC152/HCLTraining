
public class Doctor extends HospitalStaff{
    private String specialization;
    private String department;

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void DisplayDoctorDetails() {
        DisplayStaffDetails();
        System.out.println("Specialization: " + specialization);
        System.out.println("Department: " + department);
    }
    
}
