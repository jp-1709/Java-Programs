// Program-3.java
public class Program3 {

    public static String generateSeries(int a) {
        if (a <= 0) {
            throw new IllegalArgumentException("Input must be a positive integer");
        }

        if (a == 1 || a == 2) {
            return "1";
        }

        int count = (a % 2 == 0) ? a - 1 : a;

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < count; i++) {
            int oddNumber = 2 * i + 1;
            result.append(oddNumber);

            if (i < count - 1) {
                result.append(", ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("Input a = 1, Output: " + generateSeries(1));
        System.out.println("Input a = 2, Output: " + generateSeries(2));
        System.out.println("Input a = 3, Output: " + generateSeries(3));
        System.out.println("Input a = 4, Output: " + generateSeries(4));
        System.out.println("Input a = 5, Output: " + generateSeries(5));
        System.out.println("Input a = 6, Output: " + generateSeries(6));
        System.out.println("Input a = 10, Output: " + generateSeries(10));
    }
}
