import java.util.Scanner;

public class pga4{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        System.out.println("Swapped string: " + swapPairs(input));
        System.out.println("Toggled string: " + toggle(input));

        sc.close();
    }

    // Swap characters in pairs for even length words
    static String swapPairs(String input) {

        String[] words = input.split(" ");
        String result = "";

        for (String word : words) {

            if (word.length() % 2 == 0) {
                String temp = "";

                for (int i = 0; i < word.length(); i += 2) {
                    temp = temp + word.charAt(i + 1) + word.charAt(i);
                }

                result = result + temp + " ";
            } else {
                result = result + word + " ";
            }
        }

        return result;
    }

    // Toggle uppercase to lowercase and vice versa
    static String toggle(String input) {

        String result = "";

        for (char ch : input.toCharArray()) {

            if (Character.isUpperCase(ch))
                result = result + Character.toLowerCase(ch);
            else if (Character.isLowerCase(ch))
                result = result + Character.toUpperCase(ch);
            else
                result = result + ch;
        }

        return result;
    }
}