class Student extends Person {

    private int rollNo;
    private String grade;

    public Student(String name, int age, Address address, int rollNo, String grade) {

        super(name, age, address);
        this.rollNo = rollNo;
        this.grade = grade;

    }
    public int getRollNo() {
        return rollNo;
    }

    public String getGrade() {
        return grade;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }



    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override

    public void displayInfo() {

        super.displayInfo();
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Grade: " + grade);

    }

}





