import java.util.*;

public class Pga2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();

        if (n < 2) {
            System.out.println("Need at least 2 elements.");
            return;
        }

        List<Integer> numbers = new ArrayList<>();

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (Integer number : numbers) {

            if (number > max) {
                secondMax = max;
                max = number;
            } 
            else if (number > secondMax && number != max) {
                secondMax = number;
            }

            if (number < min) {
                secondMin = min;
                min = number;
            } 
            else if (number < secondMin && number != min) {
                secondMin = number;
            }
        }

        System.out.println("Second Maximum: " + secondMax);
        System.out.println("Second Minimum: " + secondMin);

        scanner.close();
    }
}