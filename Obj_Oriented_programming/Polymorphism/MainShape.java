package Obj_Oriented_programming.Polymorphism;
//Write a program with a Shape class having a method draw().
//Create subclasses Circle, Square, and Triangle that override the method.
//Demonstrate polymorphism by calling draw() using a Shape reference.
class Shape {
    public void draw(){
        System.out.println("Draw the Shape:");
    }

}

class Circle extends Shape{

   @Override
   public void draw() {
   System.out.println("Drawing the Cirlce");
   }
}

class Square extends Shape{
    @Override
    public void draw(){
    System.out.println("Drawing the Square");
    }
}


class Triangle extends Shape{
    @Override
    public void draw(){
    System.out.println("Drawing the Triangle");
    }
}

public class MainShape{
    public static void main(String[] args) {
    Shape s;                                   //reference created

    s = new Circle();
    s.draw();;

    s = new Square();
    s.draw();

    s= new Triangle();
    s.draw();


    }
}
