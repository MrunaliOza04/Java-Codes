package Object_oriented_Programming.Encapsulation;
//Create a class Employee with private fields:
//id (int)
//salary (double)
//Write methods to set values, increase salary by some percentage, and display details.

import java.util.Scanner;

public class Employee {
    private int id ;
    private double salary;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    private void increaseSalary(double salary) {
        if (salary > 10000) {
            salary += 2000;
            System.out.println("Congrajulations your salary is increased by 2000 :)");

        }else if(salary >5000 && salary <= 10000) {
            salary += 500;
            System.out.println("Congrajulations your salary is increased by 500 :)");

        }else {
            System.out.println("Enter Valid salary");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your id:-");
        int id = sc.nextInt();
        System.out.println("Enter your current Salary:- ");
        double salary = sc.nextDouble();

        Employee emp = new Employee();
        emp.setId(id);
     //   emp.setSalary(salary);
        emp.increaseSalary(salary);

        System.out.println();

        System.out.println("Thanku :)");

        sc.close();

    }

}
