package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob1;

public class CollegeStudent extends Student{
    int year ;
    String collegeName;
    CollegeStudent(String name, int age, int rollNo, String course,  int year, String collegeName){
        super( name, age, rollNo, course);
    }
    void display(){
        System.out.println("Details of the student are: "+name+", "+ age +", "+ rollNo+ ", "+ course +", "+ year+", "+collegeName);
    }
}
