
// Program-4.java
import java.util.HashMap;
import java.util.Map;

public class Program4 {
    //
    public static Map<Integer, Integer> countMultiples(int[] numbers) {
        Map<Integer, Integer> result = new HashMap<>(); // To store counts for divisors 1 to 9

        for (int divisor = 1; divisor <= 9; divisor++) {
            result.put(divisor, 0); // Initialize counts to 0
        }

        // Count multiples for each divisor
        for (int divisor = 1; divisor <= 9; divisor++) {
            int count = 0;
            for (int number : numbers) {
                if (number % divisor == 0) {
                    count++;
                }
            }
            result.put(divisor, count);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] input = { 1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30 };

        System.out.println("Input: ");
        System.out.print("[");
        for (int i = 0; i < input.length; i++) {
            System.out.print(input[i]);
            if (i < input.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        Map<Integer, Integer> output = countMultiples(input);// Get the counts of multiples

        System.out.println("\nOutput:");
        System.out.print("{");
        for (int i = 1; i <= 9; i++) {
            System.out.print(i + ": " + output.get(i));
            if (i < 9) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}
