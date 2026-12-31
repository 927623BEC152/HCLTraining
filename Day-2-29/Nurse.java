
public class Nurse extends HospitalStaff{
    private String shift;
    private String ward;

    public void setShift(String shift) {
        this.shift = shift;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public void DisplayNurseDetails() {
        DisplayStaffDetails();
        System.out.println("Shift: " + shift);
        System.out.println("Ward: " + ward);
    }
    
}
