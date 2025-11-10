public class StudentApp{

    public static void main(String[] args){
        // basic main method with no functionality yet
       
        // Constructor -> same name as class
        // got no return type
        // when we create a new object, constructor's automatically called
        Student student1 = new Student("Student 1", "111111");
        Student student2 = new Student("Student 2 ", "223344", 10, true);

        student1.isPresent();
        student1.addStudyRecord(5);

        // student2.addStudyRecord(50);

        // student1.printInfo();
        // student2.printInfo();
        student1.setName("Bashar");

        System.out.println("student name is: " + student1.getName());
    }
}       // End of StudentApp

class Student{
    private String name;
    private String studentNumber;
    private int credits;
    private boolean attendanceStatus;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCredits() {
        return credits;
    }

    public String getStudentNumber() {
        return studentNumber;
    }
    

    public Student()
    {
        name = "";
        studentNumber = "";
        credits = 0;
        attendanceStatus = false;
    }
     // constructors
    public Student(String name, String studentNumber)
    {
        this.name = name;
        this.studentNumber = studentNumber;
        credits = 0;
        attendanceStatus = false;
    }

    public Student(String name, String studentNumber, int credits, boolean attendanceStatus)
    {
        this.name = name;
        this.studentNumber = studentNumber;
        this.credits = credits;
        this.attendanceStatus = attendanceStatus;
    }

    public void addStudyRecord(int creditAmount)
    {
        if(attendanceStatus)
        {
            credits = credits + creditAmount;
        }
        else
        {
            System.out.println("the student is absent. Cant add record.");
        }
    }

    private void printCreditInfo()
    {
        System.out.print("Student has " + credits + " credits");
    }

    public void isPresent()
    {
        attendanceStatus = true;
    }

    public void isAbsent()
    {
        attendanceStatus = false;
    }
// previous fields and methods
    public void printInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("Student Number: " + studentNumber);
        printCreditInfo();
        if(attendanceStatus)
        {
            System.out.println("Student is present");
        }
        else{
            System.out.println("Student is absent");
        }
    }


}



