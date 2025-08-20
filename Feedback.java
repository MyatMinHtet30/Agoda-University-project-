import java.util.Scanner;

public class Feedback {

    public static void giveFeedback() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("We'd love to hear about your experience with Agoda!");
        System.out.println("Your feedback helps us improve our service.");

        System.out.print("Would you like to provide anonymous feedback? (yes/no): ");
        String anonymousInput = scanner.nextLine();

        if (anonymousInput.equals("yes")) {
            System.out.print("Please provide your feedback: ");
            String message = scanner.nextLine();
            if (message == null || message.isEmpty()) {
                System.out.println("Feedback process canceled.");
            } else {
                System.out.println("Thank you for your valuable feedback!");
                System.out.println("We appreciate your input and will review it promptly.");
                System.out.println("Your feedback is respected.");
            }
        } else {
            System.out.print("Please enter your name: ");
            String name = scanner.nextLine();
            if (name == null || name.isEmpty()) {
                System.out.println("Feedback process canceled.");
            } else {
                System.out.print("Please enter your email: ");
                String email = scanner.nextLine();
                if (email == null || email.isEmpty()) {
                    System.out.println("Feedback process canceled.");
                } else {
                    System.out.println("Thank you for choosing Agoda, " + name + "!");
                    System.out.print("Please provide your feedback: ");
                    String message = scanner.nextLine();
                    if (message == null || message.isEmpty()) {
                        System.out.println("Feedback process canceled.");
                    } else {
                        System.out.println("Thank you for your valuable feedback, " + name + "!");
                        System.out.println("We appreciate your input and will review it respectfully.");
                        System.out.println("You can expect a response to " + email + " if necessary.");
                    }
                }
            }
        }

        scanner.close();
    }
}
