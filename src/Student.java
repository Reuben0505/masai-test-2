class Employee extends Person {

    private int empCode;
    private String designation;
    private float salary;

    public Employee(String name, int age, Address address, int empCode, String designation, float salary) {

        super(name, age, address);
        this.empCode = empCode;
        this.designation = designation;
        this.salary = salary;

    }

    public int getEmpCode() {
        return empCode;
    }

    public String getDesignation() {
        return designation;
    }

    public float getSalary() {
        return salary;
    }

    public void setEmpCode(int empCode) {
        this.empCode = empCode;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public void applyForLeave() {
        System.out.println(getName() + " is applying for leave.");
    }

    @Override

    public void displayInfo() {

        super.displayInfo();
        System.out.println("Employee Code: " + empCode);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);

    }

}