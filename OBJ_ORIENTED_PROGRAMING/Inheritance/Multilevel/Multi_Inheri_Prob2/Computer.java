package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob2;

public class Computer extends Electronic {
    String RAM;
    String processor;

    Computer(String Brand , double price,  String RAM, String processor){
        super(Brand ,price);
        this.RAM=RAM;
        this.processor=processor;

    }

}