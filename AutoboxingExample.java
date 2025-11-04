import java.util.ArrayList;

public class AutoboxingExample {
    public static void main(String[] args) {
        // Create an ArrayList of Integer (using autoboxing)
        ArrayList<Integer> numbers = new ArrayList<>();

        // Autoboxing: the int 10 is automatically converted to an Integer
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Autoboxing: the int 40 is automatically converted to an Integer
        numbers.add(40);

        // Unboxing: converting Integer to int for arithmetic operations
        int sum = 0;
        for (Integer num : numbers) {
            sum += num; // num is unboxed to int
        }

        System.out.println("Sum of the elements: " + sum);
    }
}
