
public class HospitalStaff {
   private String name;
   private int StaffId;
   private String Salary;

   public HospitalStaff() {
   }


   public HospitalStaff(String name, int staffId, String salary) {
    this.name = name;
    StaffId = staffId;
    Salary = salary;
}

   public String getName() {
    return name;
}


   public void setName(String name) {
    this.name = name;
   }


   public int getStaffId() {
    return StaffId;
   }


   public void setStaffId(int staffId) {
    StaffId = staffId;
   }


   public String getSalary() {
    return Salary;
   }


   public void setSalary(String salary) {
    Salary = salary;
   }


   public void DisplayStaffDetails() {
       System.out.println("Name: " + name);
       System.out.println("Staff ID: " + StaffId);
       System.out.println("Salary: " + Salary);
   }
}
