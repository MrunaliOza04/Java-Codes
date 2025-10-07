package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob3;
//Base Class → Employee
//Common properties:
//name (String)
//salary (double)
//A method displayDetails() that shows these details.
//Subclass → Manager
//Inherits from Employee.
//Extra property: bonus (double).
//Needs to override displayDetails() → should show name, salary, and bonus.
//Subclass → Developer
//Inherits from Employee.
//Extra property: programmingLanguage (String).
//Needs to override displayDetails() → should show name, salary, and programming language.

public class MainEmpDetails {
    public static void main(String[] args) {
        Employee emp;
        String name = "Mrunali Oza";
        double salary = 1200000.00;
        String prgrammingLanguage = "Java";
        emp = new Devloper(name,salary,prgrammingLanguage);
        emp.displayDetails();

        System.out.println();

        String name2 = "Prathmesh Joshi";
        double salary2 = 1000000.00;
        double bonus = 1000;
        emp = new Manager(name2,salary2,bonus);
        emp.displayDetails();


    }
}
