
public class Main {
    public static void main(String[] args) {
        Reciptionist reciptionist = new Reciptionist();
        reciptionist.setName("Alex Johnson");
        reciptionist.setStaffId(201);
        reciptionist.setSalary("45000");
        reciptionist.setShift("Day");
        reciptionist.setDeskNumber("Front Desk");
        reciptionist.DisplayReciptionistDetails();

        Nurse nurse = new Nurse();
        nurse.setName("Jamie Lee");
        nurse.setStaffId(301);
        nurse.setSalary("70000");
        nurse.setShift("Night");
        nurse.setWard("Emergency");
        nurse.DisplayNurseDetails();

        Doctor doctor = new Doctor();
        doctor.setName("Dr. Smith");
        doctor.setStaffId(101);
        doctor.setSalary("120000");
        doctor.setSpecialization("Cardiology");
        doctor.setDepartment("Cardiology");
        doctor.DisplayDoctorDetails();
    }
}
