//Problem 2: Generate series of odd numbers
//For input a, generate: 1, 3, 5, ... up to a odd numbers

public class Program2 {

    public static String generateSeries(int a) {
        if (a <= 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        int count = 0;
        int currentOdd = 1;

        while (count < a) {
            result.append(currentOdd);
            currentOdd += 2; // Next odd number
            count++;

            if (count < a) {
                result.append(", ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        // Test cases from problem statement
        int[] testCases = { 1, 2, 3, 4, 5, 10 };

        for (int a : testCases) {
            System.out.println("Input a = " + a + ", Output: " + generateSeries(a));
        }
    }
}