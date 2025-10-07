package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob4;

public class Book extends LibraryItem{
    Book(String title, String author){
        super(title , author);
    }
    @Override
    public void displayInfo(){
        System.out.println("The details of the Book are : " + title +", "+ author);
    }
}
