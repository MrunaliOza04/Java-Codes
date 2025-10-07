package Object_oriented_Programming.Encapsulation;

//Create a class Student with private fields rollNo, name, and marks.
// Add methods to set/get values, and a method calculateGrade() that returns grade (A, B, C, etc.) based on marks.


import java.util.Scanner;

public class Student {


    private int rollNo;
    private String name;
    private double marks;
    private char grade1;

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    private char calculateGrade(double marks){
        if (marks>90){
           return 'A';
        } else if (marks>70 && marks>90) {
           return 'B';
        } else if (marks>60 && marks <70) {
            return 'C';
        } else if (marks >50 && marks< 60) {
            return 'D';
        }else if (marks> 36 && marks<50){
            return 'E';
        }else {
            return 'F';
        }

    }

    public static void main(String[] args) {
        Student std = new Student();
        Scanner sc = new Scanner(System.in);

        //Get the name of the student
        System.out.println("Enter the name of the students: ");      //private string name; get.name, setname

         String name1 = sc.next();
         std.setName(name1);


         //Get the roll no. of the student
        System.out.println("Enter the roll no. of the student: ");
        int rollNo = sc.nextInt();
        std.setRollNo(rollNo);

        //get the Marks of the students
        System.out.println("Enter te marks of the student: ");
        double marks = sc.nextDouble();
       std.setMarks(marks);

       std.calculateGrade(marks);


        System.out.println(std.calculateGrade(marks));
    }



}
