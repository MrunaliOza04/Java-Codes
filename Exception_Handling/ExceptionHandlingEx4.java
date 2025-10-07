package Exception_Handling;

public class ExceptionHandlingEx4 {
    // Write a program that divides two numbers using nested try-catch.
    // Inner try-catch should handle division by zero.
    // Outer try-catch should handle NullPointerException if numbers are not initialized.

    public static void main(String[] args) {
        int[] arr = {10,2,30,0,45,16};

        try{
            try{
            int div =arr[1]/arr[7];
            System.out.println(div);
            }catch (ArithmeticException e){
                System.out.println(e);
            }
            } catch (IndexOutOfBoundsException e){
            System.out.println("Enter index b/w 1-5");
            }catch (NullPointerException e) {
            System.out.println("Given arr is Null");
        }
    }
}
