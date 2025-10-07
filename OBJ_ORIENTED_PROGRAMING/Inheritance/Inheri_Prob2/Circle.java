package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob2;

public class Circle extends Shape{
    double r;
    Circle(double r){
        this.r = r;

    }
    @Override
    public void area() {
        System.out.println("the area of circle is : "+ (Math.PI*r*r));

    }
}
