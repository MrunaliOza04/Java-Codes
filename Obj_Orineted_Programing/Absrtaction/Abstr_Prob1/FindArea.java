package Obj_Orineted_Programing.Absrtaction.Abstr_Prob1;

public class FindArea {
    public static void main(String[] args) {
        Shape s;
        int l = 5;
        int b = 10;
        s= new Rectangle(l,b);
        s.area();

        int r = 4;
        s = new Circle(r);
        s.area();

    }
}
