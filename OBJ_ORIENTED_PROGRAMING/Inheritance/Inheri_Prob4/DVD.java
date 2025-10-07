package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob4;

public class DVD extends LibraryItem{
    DVD(String title, String author){
        super(title , author);
    }
    @Override
    public void displayInfo(){
        System.out.println("The details of the DVD are : " + title +", "+ author);
    }
}
