package Object_oriented_Programming.Encapsulation;


//Create a class Mobile with private fields: brand, model, price.
//Allow setting the brand and model but restrict price to be set only through a method setPrice() that accepts a password.


import java.util.Scanner;

public class Mobile {
    private String brand;
    private String model;
    private int price;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {

            this.model = model;

    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {

        this.price = price;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Mobile mob = new Mobile();
        //Select the brand name
        System.out.println("Enter the brand :");
        String brandName = sc.next();
        mob.setBrand(brandName);

        //select the model
        System.out.println("Enter the model:");
        String modelName = sc.next();
        mob.setModel(modelName);

        //set the price
        System.out.println("Enter the Pasword to set the price of the mobile:");
        String checkPassword = sc.next();
        if (checkPassword.equals("Samsung@S25Ultra#Price$")) {
            System.out.println("You can set the price");
            System.out.println("Enter the new price:");
            int newPrice = sc.nextInt();
            mob.setPrice(newPrice);
            System.out.println("Price changed! The new price of the model "+ modelName + " is: " + newPrice);
        }else {
            System.out.println("Incorrect password!.. Try Again :(");
        }
        sc.close();






    }
}
