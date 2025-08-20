import javax.swing.JOptionPane;

public class Payment {

    public static void processPayment(String paymentMethod, HotelDetails hotelDetails, String guestName, String phoneNumber, String email, String selectedRoomType, boolean extraBed, String bookingDateStr, int bookingId) {
        switch (paymentMethod) {
            case "Credit Card":
                processCreditCardPayment(hotelDetails, guestName, phoneNumber, email, selectedRoomType, extraBed, bookingDateStr, bookingId);
                System.out.println("The information for payment will be sent to the email address.");
                System.out.println("Thank you so much for using Agoda hotel reservations service!");
                break;
            case "Online Payment":
                processOnlinePayment(hotelDetails, guestName, phoneNumber, email, selectedRoomType, extraBed, bookingDateStr, bookingId);
                System.out.println("The information for payment will be sent to the email address.");
                System.out.println("Thank you so much for using Agoda hotel reservations service!");
                break;
            case "Pay at Hotel":
                processPayAtHotel(hotelDetails, guestName, phoneNumber, email, selectedRoomType, extraBed, bookingDateStr, bookingId);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid payment method selected.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void processCreditCardPayment(HotelDetails hotelDetails, String guestName, String phoneNumber, String email, String selectedRoomType, boolean extraBed, String bookingDateStr, int bookingId) {
        // Simulate credit card payment processing
        String bookingMessage = "Booking successful for " + selectedRoomType + " at " + hotelDetails.getName() + " by " + guestName + "!";
        if (extraBed) {
            bookingMessage += "\nExtra bed requested.";
        }
        sendPaymentConfirmation(guestName, phoneNumber, email, bookingDateStr, bookingId, bookingMessage + "\nProcessing Credit Card Payment...");
    }

    private static void processOnlinePayment(HotelDetails hotelDetails, String guestName, String phoneNumber, String email, String selectedRoomType, boolean extraBed, String bookingDateStr, int bookingId) {
        // Simulate online payment processing
        String bookingMessage = "Booking successful for " + selectedRoomType + " at " + hotelDetails.getName() + " by " + guestName + "!";
        if (extraBed) {
            bookingMessage += "\nExtra bed requested.";
        }
        sendPaymentConfirmation(guestName, phoneNumber, email, bookingDateStr, bookingId, bookingMessage + "\nProcessing Online Payment...");
    }

    private static void sendPaymentConfirmation(String guestName, String phoneNumber, String email, String bookingDateStr, int bookingId, String message) {
        JOptionPane.showMessageDialog(null, message + "\nPayment confirmation sent to " + guestName + " at " + phoneNumber + " on " + bookingDateStr + ". Email: " + email, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void processPayAtHotel(HotelDetails hotelDetails, String guestName, String phoneNumber, String email, String selectedRoomType, boolean extraBed, String bookingDateStr, int bookingId) {
        // Simulate pay at hotel processing
        String bookingMessage = "Booking successful for " + selectedRoomType + " at " + hotelDetails.getName() + " by " + guestName + "!";
        if (extraBed) {
            bookingMessage += "\nExtra bed requested.";
        }
        JOptionPane.showMessageDialog(null, bookingMessage + "\nPayment will be settled at the hotel on " + bookingDateStr, "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
    }
}
