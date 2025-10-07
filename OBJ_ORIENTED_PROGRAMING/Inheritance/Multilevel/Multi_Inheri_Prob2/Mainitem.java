package OBJ_ORIENTED_PROGRAMING.Inheritance.Multilevel.Multi_Inheri_Prob2;
//Electronics → Computer → Laptop
//Electronics: brand, price.
//Computer: RAM, processor.
//Laptop: weight, batteryLife.
//Print details using inheritance chain.
public class Mainitem {
    public static void main(String[] args) {
       String Brand="Dell";

        double Price= 75000.0;

        String RAM= "16GB";

       String  Processor= "Intel i7";

       String Weight="1.5kg";

       String BatteryLife =  "10 hours";
        Laptop lt = new Laptop(Brand,Price,RAM,Processor,Weight,BatteryLife);
        lt.printInfo();

    }
}
