package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob2;

public class Laptop extends Computer{
    String  weight, batteryLife;
    Laptop(String Brand , double price,  String RAM, String processor, String weight, String batteryLife){
        super(Brand , price, RAM, processor);
        this.batteryLife=batteryLife;
        this.weight=weight;

    }
    void printInfo(){
        System.out.println("The details of the laptop are: "+Brand+", " +price +", "  + RAM  + ", "  + processor +", "+ weight +", "+ batteryLife );
    }


}
