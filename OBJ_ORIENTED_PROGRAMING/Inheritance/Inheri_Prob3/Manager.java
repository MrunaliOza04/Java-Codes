package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob3;

public class Manager extends Employee{


    double bonus;
    Manager(String name , double salary , double bonus){
        super( name , salary);
        this.bonus = bonus;

    }
    @Override
    public void displayDetails(){

        System.out.println("Details of the manager are: "+ name +", "+ salary+ ", " + bonus);
    }
}
