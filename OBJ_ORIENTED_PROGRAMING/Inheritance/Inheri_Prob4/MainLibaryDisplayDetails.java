package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob4;

public class MainLibaryDisplayDetails {
    public static void main(String[] args) {
        LibraryItem lb;

        String bookName = "The Alchemist";
        String bookAuthor = "Paulo Coelho";
        lb = new Book(bookName, bookAuthor);
        lb.displayInfo();

        String magazineName = "National Geographic";
        String magazineAuthor = "Various Authors";
        lb = new Magazine(magazineName, magazineAuthor);
        lb.displayInfo();

        String DVDName = "Inception";
        String DVDAuthor = "Christopher Nolan";
        lb = new DVD(DVDName,DVDAuthor);
        lb.displayInfo();
    }
}