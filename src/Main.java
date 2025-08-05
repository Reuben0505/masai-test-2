
public class Main {

    public static void main(String[] args) {

        Address empAddress = new Address("Mumbai", "Maharashtra", "400071");


        Employee emp = new Employee("Reuben", 22, empAddress, 267789, "Software Development Engineer", 75000.00f);

        System.out.println("Employee Information:");
        emp.displayInfo();
        emp.applyForLeave();
        System.out.println();


        Address stdAddress = new Address("Delhi", "New Delh", "90001");
        Student student = new Student("Bobby", 20, stdAddress, 12345, "A");
        System.out.println("Student Information:");
        student.displayInfo();

    }
}