package railway.reservation;

import railway.reservation.entities.Booking;
import railway.reservation.entities.Train;
import railway.reservation.entities.User;
import railway.reservation.services.TrainService;
import railway.reservation.services.UserService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

public class App {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static TrainService trainService;
    private static UserService userService;
    private static List<Train> lastSearchResults = new ArrayList<>();
    private static Train selectedTrain;
    private static String selectedSource;
    private static String selectedDestination;

    public static void main(String[] args) {
        System.out.println("=== Railway Reservation System ===");

        try {
            userService = new UserService();
            trainService = new TrainService();
        } catch (IOException e) {
            System.out.println("Failed to load data files. " + e.getMessage());
            return;
        }

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String input = SCANNER.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue; // restart loop
            }

            switch (choice) {
                case 1: handleSignUp(); break;
                case 2: handleLogin(); break;
                case 3: handleViewBookings(); break;
                case 4: handleSearchTrains(); break;
                case 5: handleSelectTrainFromResults(); break;
                case 6: handleBookTicket(); break;
                case 7: handleCancelBooking(); break;
                case 8:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
            System.out.println();
        }

    }

    private static void printMenu() {
        System.out.println("--------------------------------------------------");
        System.out.println("1. Sign up");
        System.out.println("2. Login");
        System.out.println("3. View my bookings");
        System.out.println("4. Search trains");
        System.out.println("5. Select a train from last results");
        System.out.println("6. Book a seat on the selected train");
        System.out.println("7. Cancel a booking");
        System.out.println("8. Exit");
        System.out.println("--------------------------------------------------");
    }

    private static void handleSignUp() {
        System.out.println("*********** Sign Up ***********\n");
        System.out.println("(Type 'exit' anytime to cancel sign up)");

        // Name
        String name;
        while (true) {
            System.out.print("Name (required): ");
            name = SCANNER.nextLine().trim();
            if (checkExit(name)) return;
            if (name.isEmpty()) {
                System.out.println(" Name is required. Please try again.");
            } else {
                break;
            }
        }

        // Email
        String email;
        while (true) {
            System.out.print("Email (required):");
            email = SCANNER.nextLine().trim();
            if (checkExit(email)) return;
            if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.(com|org|net|edu|gov|in)$")) {
                System.out.println("Invalid email format. Please try again.");
            } else {
                final String checkEmail = email;
                boolean emailExists = userService.getAllUsers().stream()
                        .anyMatch(u -> u.getEmail() != null && u.getEmail().equalsIgnoreCase(checkEmail));
                if (emailExists) {
                    System.out.println(" This email is already registered. Please try another.");
                } else {
                    break;
                }
            }
        }


        // Phone
        String phone;
        while (true) {
            System.out.print("Phone Number (required):");
            phone = SCANNER.nextLine().trim();
            if (checkExit(phone)) return;
            if (!phone.matches("^[0-9]{10}$")) {
                System.out.println("Invalid phone number. Must be exactly 10 digits. Please try again.");
            } else {
                // copy to final variable for lambda
                final String checkPhone = phone;
                boolean phoneExists = userService.getAllUsers().stream()
                        .anyMatch(u -> u.getPhoneNumber() != null && u.getPhoneNumber().equals(checkPhone));
                if (phoneExists) {
                    System.out.println("This phone number is already registered. Please try another.");
                } else {
                    break;
                }
            }
        }

        // Password
        String password;
        while (true) {
            System.out.print("Password (required):");
            password = SCANNER.nextLine().trim();
            if (checkExit(password)) return;
            if (!password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
                System.out.println("Weak password. Must be 8+ chars, include upper, lower, digit & special char.");
            } else {
                break;
            }
        }

        // Create new user object
        User u = new User();
        u.setName(name);
        u.setEmail(email);
        u.setPhoneNumber(phone);
        u.setPassword(password);

        // Initialize defaults for new user
        u.setBookings(new ArrayList<Booking>());
        u.setLoyaltyPoints(0);
        u.setRole("USER");
        u.setAccountStatus("ACTIVE");

        boolean success = userService.signUp(u);

        if (success) {
            System.out.println("Sign up successful! You can now log in.");
        } else {
            // signUp() already prints the exact reason
            System.out.println("Sign up failed.");
        }
    }

    private static void handleLogin() {
        System.out.println("*********** Login ***********\n");
        String name = readLine("Name: ");
        String password = readLine("Password: ");
        System.out.println(userService.loginUser(name, password)
                ? "Login successful!"
                : "Login failed! Please sign up first, or check your username and password.");
    }

    private static void handleViewBookings() {
        System.out.println("*********** My Bookings ***********\n" );
        userService.fetchBookings();
    }

    private static void handleSearchTrains() {
        System.out.println("*********** Search Trains ***********\n");
        selectedTrain = null;

        selectedSource = readLine("Source station: ")
                .trim()
                .replaceAll("\\s+", " ")
                .toLowerCase();

        selectedDestination = readLine("Destination station: ")
                .trim()
                .replaceAll("\\s+", " ")
                .toLowerCase();

        lastSearchResults = trainService.findTrains(selectedSource, selectedDestination, null, false);

        if (lastSearchResults.isEmpty()) {
            System.out.println("No trains found for the given route.");
        } else {
            printTrains(lastSearchResults);
        }
    }

    private static void handleSelectTrainFromResults() {
        if (lastSearchResults.isEmpty()) {
            System.out.println("No search results yet. Please search trains first (option 4).");
            return;
        }
        int idx = readInt("Select train number from the list (1-" + lastSearchResults.size() + "): ");
        if (idx < 1 || idx > lastSearchResults.size()) {
            System.out.println("Invalid selection.");
            return;
        }
        selectedTrain = lastSearchResults.get(idx - 1);
        System.out.println("Selected Train: " + selectedTrain.getTrainName() + " (" + selectedTrain.getTrainNumber() + ")");
    }

    private static void handleBookTicket() {
        System.out.println("*********** Book Ticket ***********\n");

        //  Check if user is logged in
        if (userService.getCurrentUser() == null) {
            System.out.println("\nYou must be logged in to book.");
            System.out.println("Please log in first from the main menu.\n");
            return;
        }

        // Check if train is selected
        if (selectedTrain == null) {
            System.out.println("\nNo train selected yet.");
            System.out.println("To continue: First search for trains (option 4), then select a train (option 5), and finally book (option 6).\n");
            return;
        }

        // Travel Date
        LocalDate travelDate;
        try {
            travelDate = LocalDate.parse(readLine("Travel Date (YYYY-MM-DD): ").trim());
        } catch (Exception e) {
            System.out.println("Invalid date format.");
            return;
        }

        //  Available Seats
        List<String> availableSeats = new ArrayList<>();
        if (selectedTrain.getSeatLayout() != null) {
            selectedTrain.getSeatLayout().forEach((seat, available) -> {
                if (Boolean.TRUE.equals(available)) availableSeats.add(seat);
            });
        }
        if (availableSeats.isEmpty()) {
            System.out.println("No seats available.");
            return;
        }

        //  Number of Passengers
        int passengerCount = 0;
        while (true) {
            passengerCount = readInt("How many passengers? ");
            if (passengerCount < 1) {
                System.out.println("Please enter at least 1 passenger.");
            } else if (passengerCount > availableSeats.size()) {
                System.out.println("Only " + availableSeats.size() + " seat(s) available. Enter a smaller number.");
            } else {
                break;
            }
        }

        // Collect Passenger Details & Seat Selection
        List<Booking> bookingsToAdd = new ArrayList<>();
        for (int i = 0; i < passengerCount; i++) {
            System.out.println("\n== Passenger " + (i + 1) + " Details ==");
            String passengerName = readLine("Full Name: ").trim();
            LocalDate dob;
            while (true) {
                try {
                    dob = LocalDate.parse(readLine("Date of Birth (YYYY-MM-DD): ").trim());
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid date. Please enter in YYYY-MM-DD format.");
                }
            }
            String gender;
            while (true) {
                gender = readLine("Gender (M/F): ").trim().toUpperCase();
                if (gender.equals("M") || gender.equals("F")) break;
                else System.out.println("Invalid input. Enter M or F.");
            }
            String address = readLine("Address: ").trim();

            // Seat Selection
            System.out.println("\nAvailable seats:");
            for (int j = 0; j < availableSeats.size(); j++) {
                System.out.println((j + 1) + ". " + availableSeats.get(j));
            }
            int seatChoice;
            while (true) {
                seatChoice = readInt("Choose a seat number from the list: ");
                if (seatChoice < 1 || seatChoice > availableSeats.size()) {
                    System.out.println("Invalid choice. Try again.");
                } else {
                    break;
                }
            }
            String chosenSeat = availableSeats.remove(seatChoice - 1);

            // Calculate departure & arrival
            LocalDateTime departure = buildDateTime(selectedTrain.getSchedule(), selectedSource, travelDate);
            LocalDateTime arrival = buildDateTime(selectedTrain.getSchedule(), selectedDestination, travelDate);
            if (departure == null || arrival == null) {
                System.out.println("Error: Could not calculate departure/arrival time. Check source/destination.");
                return;
            }

            if (arrival.isBefore(departure)) {
                arrival = arrival.plusDays(1);
            }

            // Create Booking object
            Booking booking = new Booking(
                    generateBookingId(),
                    selectedTrain.getTrainId(),
                    userService.getCurrentUser().getUserId(),
                    passengerName,
                    calculateAge(dob),
                    gender,
                    selectedSource,
                    selectedDestination,
                    chosenSeat,
                    extractCoach(chosenSeat),
                    travelDate,
                    departure,
                    arrival,
                    selectedTrain.getTicketPrice(),
                    "CONFIRMED",
                    "UPI",
                    "PAID",
                    LocalDateTime.now()
            );
            userService.getCurrentUser().setAddress(address);
            bookingsToAdd.add(booking);
        }

        // Booking Summary
        System.out.println("\n*********** Booking Summary ***********\n");
        System.out.println("Train: " + selectedTrain.getTrainName() + " (" + selectedTrain.getTrainNumber() + ")");
        System.out.println("Travel Date: " + travelDate);
        double totalFare = 0;
        for (int i = 0; i < bookingsToAdd.size(); i++) {
            Booking b = bookingsToAdd.get(i);
            totalFare += b.getFare();
            System.out.println((i + 1) + ". " + b.getPassengerName() + " (" + b.getPassengerGender() + ", " + b.getPassengerAge() + " yrs) | Seat: " + b.getSeatNumber());
        }
        System.out.println("Total Fare: ₹" + totalFare);

        String confirm = readLine("Confirm booking? (Y/N): ").trim().toUpperCase();
        if (!confirm.equals("Y")) {
            System.out.println("Booking cancelled.");
            return;
        }

        //  Save Bookings
        for (Booking b : bookingsToAdd) {
            userService.addBookingToCurrentUser(b);
            selectedTrain.getSeatLayout().put(b.getSeatNumber(), false);
        }
        selectedTrain.setAvailableSeats(selectedTrain.getAvailableSeats() - bookingsToAdd.size());
        trainService.addOrUpdateTrain(selectedTrain);

        System.out.println("\nBooking successful!");
        for (Booking b : bookingsToAdd) {
            System.out.println("Booking ID: " + b.getBookingId() + " | Seat: " + b.getSeatNumber());
        }
    }

    // Helper to calculate age
    private static int calculateAge(LocalDate dob) {
        return LocalDate.now().getYear() - dob.getYear();
    }

    private static void handleCancelBooking() {
        System.out.println("*********** Cancel Booking ***********\n");
        if (userService.getCurrentUser() == null) {
            System.out.println("You must be logged in to cancel a booking.");
            return;
        }
        String bookingId = readLine("Enter Booking ID to cancel: ");
        if (isBlank(bookingId)) {
            System.out.println("Booking ID cannot be empty.");
            return;
        }
        if (!userService.cancelBooking(bookingId)) {
            System.out.println("Cancellation failed.");
        }
    }

    // -------- Helpers --------

    private static void printTrains(List<Train> trains) {
        System.out.println("Found " + trains.size() + " train(s):");
        for (int i = 0; i < trains.size(); i++) {
            Train t = trains.get(i);
            System.out.println((i + 1) + ". " + t.getTrainName() + " (" + t.getTrainNumber() + ")"
                    + " | " + t.getSourceStation() + " -> " + t.getDestinationStation()
                    + " | Running: " + (t.isRunningStatus() ? "Yes" : "No")
                    + " | Seats: " + t.getAvailableSeats() + "/" + t.getTotalSeats());
        }
    }

    private static String extractCoach(String seatCode) {
        int idx = seatCode.indexOf('-');
        return idx > 0 ? seatCode.substring(0, idx) : "";
    }

    public static LocalDateTime buildDateTime(Map<String, String> schedule, String station, LocalDate date) {
        if (station == null) {
            throw new IllegalArgumentException("Station is not selected.");
        }


        String timeStr = null;
        for (String key : schedule.keySet()) {
            if (key.equalsIgnoreCase(station)) {
                timeStr = schedule.get(key);
                break;
            }
        }

        if (timeStr == null) {
            throw new IllegalArgumentException("Station " + station + " not found in train schedule.");
        }

        LocalTime time = LocalTime.parse(timeStr);
        return LocalDateTime.of(date, time);
    }

    private static String readLine(String prompt) {
        System.out.print(prompt + " ");
        System.out.flush();
        return SCANNER.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static String generateBookingId() {
        return "B" + UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
    private static boolean checkExit(String input) {
        if (input.equalsIgnoreCase("exit")) {
            System.out.println("Sign up cancelled. Returning to main menu.");
            return true;
        }
        return false;
    }
}
