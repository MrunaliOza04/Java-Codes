package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob4;

public class Magazine extends LibraryItem{
    Magazine( String title, String author ){
        super(title , author);
    }
    @Override
    public void displayInfo(){
        System.out.println("The details of the Magazine are : " + title +", " +author);
    }
}
