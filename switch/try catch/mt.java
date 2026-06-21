public class mt {
    public static void main(String[] args) {
        try {
            int[] numbers = {1, 2, 3};
            System.out.println(numbers[5]); // ArrayIndexOutOfBoundsException
            int result = 10 / 0;            // ArithmeticException
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index out of range: " + e.getMessage());
        } 
        catch (ArithmeticException e) {
            System.out.println("Division by zero error: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("General exception: " + e.getMessage());
        }
    }
}