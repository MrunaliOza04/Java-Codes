package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob4;

public class LibraryItem {
    String title;
    String author;
    LibraryItem(String title, String author ){
        this.author=author;
        this.title=title;
    }
    public void displayInfo(){
        System.out.println("Display details");
    }
}
