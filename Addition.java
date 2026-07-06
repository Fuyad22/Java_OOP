import java.util.Scanner;

public class Addition {
    public static void main(String[] args) {
        int number1, number2;

        if (args.length >= 2) {
            number1 = Integer.parseInt(args[0]);
            number2 = Integer.parseInt(args[1]);
        } else {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter first integer: ");
            number1 = input.nextInt();
            System.out.print("Enter second integer: ");
            number2 = input.nextInt();
        }

        int sum = number1 + number2;
        System.out.printf("Sum is: %d%n", sum);
    }

}