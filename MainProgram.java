import javax.swing.JOptionPane;

public class MainProgram {

    public static void main(String[] args) {
        // Display welcome message
        JOptionPane.showMessageDialog(null, "Welcome to Agoda Hotel Reservation Service!");

        boolean continueExecution = true;

        while (continueExecution) {
            // Array of options
            String[] options = {
                    "Hotel Details",
                    "Booking",
                    "Promotion",
                    "Feedback",
                    "Top Destinations",
                    "Ferry",
                    "Activities"
            };

            String selectedOption = (String) JOptionPane.showInputDialog(
                    null,
                    "Choose an option:",
                    "Select Option",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]);

            // Check if user canceled or closed the dialog
            if (selectedOption == null) {
                continueExecution = false; // Exit the loop and end the program
                JOptionPane.showMessageDialog(null, "Thank you so much for using Agoda.");
                break;
            }

            // Handle selected option
            switch (selectedOption) {
                case "Hotel Details":
                    HotelDetails.handleHotelDetails();
                    break;
                case "Booking":
                    Booking.makeBooking();
                    break;
                case "Promotion":
                    JOptionPane.showMessageDialog(null, "Promotion details coming soon!");
                    break;
                case "Feedback":
                    Feedback.giveFeedback();
                    break;
                case "Top Destinations":
                    JOptionPane.showMessageDialog(null, "Top destinations information coming soon!");
                    break;
                case "Ferry":
                    JOptionPane.showMessageDialog(null, "Ferry details coming soon!");
                    break;
                case "Activities":
                    JOptionPane.showMessageDialog(null, "Activities information coming soon!");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option selected!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
