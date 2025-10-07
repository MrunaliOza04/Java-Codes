package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob1;
//Person → Student → CollegeStudent
//Person: name, age.
//Student: rollNo, course.
//CollegeStudent: year, collegeName.
//Display full details of a college student.
public class Person {
    String name;
    int age;
    Person(String name, int age){
        this.name=name;
        this.age=age;
    }

}
