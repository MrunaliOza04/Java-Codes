package Obj_Orineted_Programing.Absrtaction.Abstr_Prob1;

public class Rectangle extends Shape{
    int length;
    int  breath;
    Rectangle(int length , int breath){
        this.breath=breath;
        this.length=length;
    }

    @Override
    public void area(){

        System.out.println("The area of the rectangle is : " + (length * breath));
    }

}
