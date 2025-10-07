package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob3;

public class Devloper extends Employee{
   String programmingLanguage;
   Devloper(String name , double salary , String programmingLanguage ){
       super( name , salary);
       this.programmingLanguage = programmingLanguage;

   }
   @Override
    public void displayDetails(){
       System.out.println("Details of the developer are: " + name +", "+salary+", "+ programmingLanguage);
   }
}
