package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob1;

public class Student extends Person{
    int rollNo;
    String course;
    Student(String name, int age, int rollNo, String course){
        super(name , age);
        this.rollNo=rollNo;
        this.course=course;
    }
}
