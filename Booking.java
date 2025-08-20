import javax.swing.*;

public class Booking {

    private static HotelDetails hotelDetails;
    private static int bookingIdCounter = 1000; // Starting booking ID
    private static final double EXTRA_BED_PRICE = 20.0; // Price for extra bed per night

    public static void makeBooking() {
        HotelDetails[] hotels = HotelDetails.getHotels();

        String[] hotelNames = new String[hotels.length];
        for (int i = 0; i < hotels.length; i++) {
            hotelNames[i] = hotels[i].getName();
        }

        String selectedHotel = (String) JOptionPane.showInputDialog(
                null,
                "Choose a hotel to book a room:",
                "Hotel Selection",
                JOptionPane.PLAIN_MESSAGE,
                null,
                hotelNames,
                hotelNames[0]);

        if (selectedHotel != null) {
            boolean hotelFound = false;
            for (HotelDetails hotel : hotels) {
                if (hotel.getName().equals(selectedHotel)) {
                    hotelDetails = hotel;
                    handleBooking();
                    hotelFound = true;
                    break;
                }
            }
            if (!hotelFound) {
                JOptionPane.showMessageDialog(null, "Hotel details not found for " + selectedHotel, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void handleBooking() {
        boolean bookingInProgress = true;

        while (bookingInProgress) {
            String selectedRoomType = selectRoomType();
            if (selectedRoomType == null) {
                return; // User canceled or no room type selected
            }

            int numRooms = selectNumberOfRooms();
            if (numRooms <= 0) {
                return; // Invalid number of rooms
            }

            boolean extraBed = selectExtraBed();
            if (extraBed) {
                // Add extra bed price to the total price
                double extraBedPrice = EXTRA_BED_PRICE * numRooms;
                System.out.println("Extra bed added. Additional charge: $" + extraBedPrice);
            }

            int numDays = selectNumberOfDays();
            if (numDays <= 0) {
                return; // Invalid number of days
            }

            // Get payment method
            String[] paymentMethods = {"Credit Card", "Online Payment", "Pay at Hotel"};
            String selectedPayment = (String) JOptionPane.showInputDialog(
                    null,
                    "Choose a payment method:",
                    "Payment Method",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    paymentMethods,
                    paymentMethods[0]);

            if (selectedPayment != null) {
                processBooking(selectedRoomType, numRooms, extraBed, numDays, selectedPayment);
                
                // Ask if user wants to book more rooms
                int option = JOptionPane.showConfirmDialog(null, "Do you want to book more rooms?", "Book More Rooms", JOptionPane.YES_NO_OPTION);
                if (option != JOptionPane.YES_OPTION) {
                    bookingInProgress = false;
                }
            } else {
                return; // User canceled payment selection
            }
        }
    }

    private static String selectRoomType() {
        String[] roomTypes = {
                "Single bed - $50 per night",
                "Double bed - $80 per night",
                "Honeymoon suite - $150 per night",
                "Family room - $120 per night"
        };

        return (String) JOptionPane.showInputDialog(
                null,
                "Choose a room type:",
                "Room Type Selection",
                JOptionPane.PLAIN_MESSAGE,
                null,
                roomTypes,
                roomTypes[0]);
    }

    private static int selectNumberOfRooms() {
        String input = JOptionPane.showInputDialog(null, "Enter the number of rooms:", "Number of Rooms", JOptionPane.PLAIN_MESSAGE);
        if (input == null || input.equals("0")) {
            return 0; // User canceled or entered 0
        }
        int check = Integer.parseInt(input);
        if (check < 1) {
            JOptionPane.showMessageDialog(null, "Invalid input for number of rooms. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return -1; // Invalid input
        }
        return check;
    }

    private static boolean selectExtraBed() {
        int option = JOptionPane.showConfirmDialog(null, "Do you want to add an extra bed for $20 per night?", "Extra Bed", JOptionPane.YES_NO_OPTION);
        return option == JOptionPane.YES_OPTION;
    }

    private static int selectNumberOfDays() {
        String input = JOptionPane.showInputDialog(null, "Enter the number of days you want to stay:", "Number of Days", JOptionPane.PLAIN_MESSAGE);
        if (input == null || input.equals("0")) {
            return 0; // User canceled or entered 0
        }
        int check = Integer.parseInt(input);
        if (check < 1) {
            JOptionPane.showMessageDialog(null, "Invalid input for number of days. Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
            return -1; // Invalid input
        }
        return check;
    }

    private static void processBooking(String selectedRoomType, int numRooms, boolean extraBed, int numDays, String selectedPayment) {
        int bookingId = generateBookingId();
        String bookingDateStr = JOptionPane.showInputDialog(null, "Enter the date for booking (DD-MM-YY):", "Booking Date", JOptionPane.PLAIN_MESSAGE);

        String guestName = JOptionPane.showInputDialog(null, "Enter your name:", "Guest Name", JOptionPane.PLAIN_MESSAGE);
        String phoneNumber = JOptionPane.showInputDialog(null, "Enter your phone number:", "Phone Number", JOptionPane.PLAIN_MESSAGE);
        String email = JOptionPane.showInputDialog(null, "Enter your email address:", "Email Address", JOptionPane.PLAIN_MESSAGE);

        if (guestName != null && !guestName.isEmpty() &&
                phoneNumber != null && !phoneNumber.isEmpty() &&
                email != null && !email.isEmpty()) {
            double totalPrice = calculateTotalPrice(selectedRoomType, numRooms, extraBed, numDays);

            // Display the booking details with the total price
            String bookingMessage = "Booking confirmed with Booking ID: " + bookingId + "\n" +
                    "🏨 Hotel Name      : " + hotelDetails.getName() + "\n" +
                    "🛏️ Room Type       : " + selectedRoomType + "\n" +
                    "👤 Guest Name      : " + guestName + "\n" +
                    "📞 Phone Number    : " + phoneNumber + "\n" +
                    "✉ Email Address   : " + email + "\n" +
                    "🏠 Number of Rooms : " + numRooms + "\n" +
                    (extraBed ? "🛏️ Extra Bed       : Yes\n" : "🛏️ Extra Bed       : No\n") +
                    "📅 Booking Date    : " + bookingDateStr + "\n" +
                    "🕒 Check-in Time   : 12:00 PM\n" + // Fixed check-in time
                    "📅 Number of Days  : " + numDays + "\n" +
                    "💰 Total Price     : $" + totalPrice + "\n"; // Include the total price
            System.out.println("***********************************************");
            System.out.println("             Booking Information");
            System.out.println("***********************************************");
            System.out.println(bookingMessage); // Print the booking details to console
            System.out.println();

            // Process payment
            Payment.processPayment(selectedPayment, hotelDetails, guestName, phoneNumber, email, selectedRoomType, extraBed, bookingDateStr, bookingId);
        } else {
            JOptionPane.showMessageDialog(null, "Name, phone number, and email are required for booking.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static double calculateTotalPrice(String selectedRoomType, int numRooms, boolean extraBed, int numDays) {
        double pricePerNight = 0.0;

        // Set the price based on the selected room type
        switch (selectedRoomType) {
            case "Single bed - $50 per night":
                pricePerNight = 50.0;
                break;
            case "Double bed - $80 per night":
                pricePerNight = 80.0;
                break;
            case "Honeymoon suite - $150 per night":
                pricePerNight = 150.0;
                break;
            case "Family room - $120 per night":
                pricePerNight = 120.0;
                break;
        }

        double totalPrice = pricePerNight * numRooms * numDays;

        // Add extra bed price if selected
        if (extraBed) {
            totalPrice += EXTRA_BED_PRICE * numRooms * numDays;
        }

        return totalPrice;
    }

    private static int generateBookingId() {
        return bookingIdCounter++;
    }
}
