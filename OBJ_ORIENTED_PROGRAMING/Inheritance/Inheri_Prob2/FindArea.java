package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob2;

import java.util.Scanner;

//Shape → Circle & Rectangle
//Class Shape has a method area().
//Subclasses Circle and Rectangle implement their own area() logic.
//Take input from user for dimensions and calculate area.
public class FindArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         Shape s;

        System.out.println("Enter the parameters of Rectangle: ");
        int length = sc.nextInt();
        int breadth = sc.nextInt();
         s = new Rectangle(length,breadth);
         s.area();

        System.out.println();

        System.out.println("Enter the parameters of Circle: ");
        int radius = sc.nextInt();
         s = new Circle(radius);
         s.area();
    }
}
