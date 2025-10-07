package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob1;

public class MainInsan {
    public static void main(String[] args) {
       CollegeStudent s;
        String name = "Mrunali Oza";
        int age = 21;
        int rollNo  = 42;
        String course = "ENTC";
        int year = 4;
        String collegeName = " D Y Patil ";
        s = new CollegeStudent(name, age, rollNo, course,year,collegeName);
        s.display();
    }
}
