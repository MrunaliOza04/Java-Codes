package OBJ_ORIENTED_PROGRAMING.Inheritance.Inheri_Prob1;

//Animal → Dog & Cat
//Create a base class Animal with a method sound().
//Subclasses Dog and Cat should override it.
//Print different sounds for each animal.
public class MainAnimal {
    public static void main(String[] args) {
        Animal a;
        a= new Dog();
        a.sound();

        a= new Cat();
        a.sound();
    }
}
