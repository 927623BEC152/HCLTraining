

public class Reciptionist extends HospitalStaff{
    private String shift;
    private String deskNumber;

    public void setShift(String shift) {
        this.shift = shift;
    }

    public void setDeskNumber(String deskNumber) {
        this.deskNumber = deskNumber;
    }

    public void DisplayReciptionistDetails() {
        DisplayStaffDetails();
        System.out.println("Shift: " + shift);
        System.out.println("Desk Number: " + deskNumber);
    }
    
}
