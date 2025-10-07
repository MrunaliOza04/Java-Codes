package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob2;

public class Rectangle extends Shape{
    int l,b;
    Rectangle(int l, int b){
        this.l = l;
        this.b = b;
    }

    @Override
    public void area(){
        System.out.println("Area of the rectangle is: " +(l*b));

    }
}
