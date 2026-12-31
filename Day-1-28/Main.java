public class Main {
    public static void main (String args[]){
       /*Office ob = new Office();
        ob.name = "John Doe";
        ob.age = 30;
        ob.Status = "Manager";
        ob.phoneNumber = 1234567890L;
        ob.Employee();

        Office ob1 = new Office();
        ob1.name = "Jane Smith";
        ob1.age = 25;
        ob1.Status = "Employee";
        ob1.phoneNumber = 9876543210L;
        ob1.Manager();*/

        hotel h = new hotel();
        h.setName("Grand Hotel");
        h.setAge(10);
        h.setType("Luxury");
        h.setPhoneNumber(1234567890L);

        System.out.println("Hotel Name: " + h.getName());
        System.out.println("Hotel Age: " + h.getAge()); 
         System.out.println("Hotel Type: " + h.getType());
        System.out.println("Hotel Phone Number: " + h.getPhoneNumber());
        


    }
}