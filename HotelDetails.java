public class HotelDetails {
    // Array of hotels
    private static HotelDetails[] hotels = {
        new HotelDetails("Siam Kempinski Hotel Bangkok", "991/9 Rama I Road", "Bangkok", "Bangkok", "10330", 500, 4.5),
        new HotelDetails("Anantara Riverside Bangkok Resort", "257/1-3 Charoen Nakhon Road", "Bangkok", "Bangkok", "10600", 300, 4.2),
        new HotelDetails("Amari Phuket", "2 Meun-Ngern Road, Patong Beach", "Phuket", "Phuket", "83150", 150, 4.6),
        new HotelDetails("Rayavadee Krabi", "214 Tambon Ao Nang", "Krabi", "Krabi", "81000", 100, 4.8),
        new HotelDetails("Mandarin Oriental, Bangkok", "48 Oriental Avenue", "Bangkok", "Bangkok", "10500", 400, 4.7),
        new HotelDetails("Banyan Tree Phuket", "33, 33/27 Moo 4, Srisoonthorn Road", "Phuket", "Phuket", "83110", 250, 4.3),
        new HotelDetails("The Nai Harn Phuket", "23/3 Moo 1, Vises Road, Rawai, Muang", "Phuket", "Phuket", "83130", 120, 4.4),
        new HotelDetails("Four Seasons Resort Koh Samui", "219 Moo 5, Angthong", "Koh Samui", "Surat Thani", "84140", 150, 4.9),
        new HotelDetails("COMO Point Yamu, Phuket", "225 Moo 7, Paklok", "Phuket", "Phuket", "83110", 180, 4.1),
        new HotelDetails("InterContinental Samui Baan Taling Ngam Resort", "295 Moo 3, Taling Ngam Beach", "Koh Samui", "Surat Thani", "84140", 300, 4.5)
    };

    // Fields
    private String name;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private int availableNoOfRoom;
    private double rating;

    // Constructor with parameters
    public HotelDetails(String name, String address, String city, String state, String zipCode, int availableNoOfRoom, double rating) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.availableNoOfRoom = availableNoOfRoom;
        this.rating = rating;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public int getAvailableNoOfRoom() {
        return availableNoOfRoom;
    }

    public void setAvailableNoOfRoom(int availableNoOfRoom) {
        this.availableNoOfRoom = availableNoOfRoom;
    }
    
    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    // Method to display hotel details in the console
    public void displayDetails() {
        String message = "------------------------------------------------- \n" +
        				 "🏨 Hotel Name    : " + name + "\n" +
                         " ⚲ Address       : " + address + "\n" +
                         "🌁 City          : " + city + "\n" +
                         "🌁 State         : " + state + "\n" +
                         "📮 Zip Code      : " + zipCode + "\n" +
                         "🏘️ Available Number of Rooms: " + availableNoOfRoom + "\n" +
                         "★ Rating        : " + getStarsForRating(rating) + " (" + rating + ")\n";
        System.out.println(message);
    }
    
    // Method to generate star rating representation
    private String getStarsForRating(double rating) {
        int numberOfStars = (int) rating;
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < numberOfStars; i++) {
            stars.append("★");
        }
        return stars.toString();
    }

    // Static method to retrieve hotels array
    public static HotelDetails[] getHotels() {
        return hotels;
    }

    // Static method to handle displaying hotel details
    public static void handleHotelDetails() {
        // Display all hotel details
        for (HotelDetails hotel : hotels) {
            hotel.displayDetails();
        }
    }
}
