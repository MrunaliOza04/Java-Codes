package Obj_Orineted_Programing.Absrtaction.Abstr_Prob1;

public class Circle extends Shape{
    int radius;
    Circle(int radius){
        this.radius=radius;
    }
    @Override
    public void area(){
        System.out.println("The area of the circle is : " + (Math.PI*radius*radius));
    }
}
