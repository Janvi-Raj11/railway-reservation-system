package railway.reservation.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import railway.reservation.entities.Booking;
import railway.reservation.entities.User;
import railway.reservation.util.PasswordUtils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class UserService {

    private static final String USER_FILE_PATH =
            Paths.get(System.getProperty("user.dir"), "app", "data", "user_data.json").toString();

    private final ObjectMapper objectMapper;

    private List<User> userList = new ArrayList<>();
    private User currentUser;

    public UserService() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        readUsersFromFile();
    }

    public UserService(User user) {
        this();
        this.currentUser = user;
    }

    // ------------------- FILE HANDLING -------------------
    private void readUsersFromFile() {
        try {
            File file = new File(USER_FILE_PATH);

            if (!file.exists()) {
                if (file.getParentFile() != null) {
                    file.getParentFile().mkdirs();
                }
                this.userList = new ArrayList<>();
                objectMapper.writeValue(file, this.userList);
                return;
            }

            List<User> loaded = objectMapper.readValue(file, new TypeReference<List<User>>() {});
            this.userList = (loaded != null) ? loaded : new ArrayList<>();

            boolean changed = false;
            for (User u : this.userList) {
                if ((u.getHashedPassword() == null || u.getHashedPassword().trim().isEmpty())
                        && u.getPassword() != null && !u.getPassword().trim().isEmpty()) {
                    String hashed = PasswordUtils.hashPassword(u.getPassword().trim());
                    u.setHashedPassword(hashed);
                    u.setPassword(null);
                    changed = true;
                }
            }
            if (changed) {
                saveUserListToFile();
            }

        } catch (IOException e) {
            System.err.println("Error loading user data: " + e.getMessage());
            this.userList = new ArrayList<>();
        }
    }

    private void saveUserListToFile() {
        try {
            File file = new File(USER_FILE_PATH);
            if (file.getParentFile() != null) {
                file.getParentFile().mkdirs();
            }
            objectMapper.writeValue(file, userList);
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    // ------------------- AUTHENTICATION -------------------
    public boolean loginUser(String name, String plainPassword) {
        if (name == null || plainPassword == null) return false;

        final String nm = name.trim();
        final String pw = plainPassword.trim();
        if (nm.isEmpty() || pw.isEmpty()) return false;

        Optional<User> foundUser = userList.stream()
                .filter(u -> u.getName() != null && u.getHashedPassword() != null)
                .filter(u -> u.getName().equalsIgnoreCase(nm)
                        && PasswordUtils.checkPassword(pw, u.getHashedPassword()))
                .findFirst();

        if (foundUser.isPresent()) {
            this.currentUser = foundUser.get();
            return true;
        }
        return false;
    }

    public boolean signUp(User newUser) {
        if (newUser == null) {
            System.out.println(" Invalid user details.");
            return false;
        }

        String nm = newUser.getName();
        String em = newUser.getEmail();
        String pw = newUser.getPassword();
        String ph = newUser.getPhoneNumber();

        // 1. Check required fields
        if (nm == null || nm.trim().isEmpty() ||
                em == null || em.trim().isEmpty() ||
                pw == null || pw.trim().isEmpty() ||
                ph == null || ph.trim().isEmpty()) {
            System.out.println(" All fields are required.");
            return false;
        }

        // 2. Validate email format (strict)
        if (!em.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) {
            System.out.println("Invalid email format.");
            return false;
        }


        // 3. Validate phone number (exactly 10 digits)
        if (!ph.matches("^[0-9]{10}$")) {
            System.out.println(" Invalid phone number. Must be exactly 10 digits.");
            return false;
        }

        // 4. Validate strong password
        if (!pw.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
            System.out.println("Weak password. Must be 8+ chars, include upper, lower, digit & special char.");
            return false;
        }

        // 5. Check if user already exists (name, email, or phone)
        boolean exists = userList.stream().anyMatch(u ->
                (u.getEmail() != null && u.getEmail().equalsIgnoreCase(em)) ||
                        (u.getPhoneNumber() != null && u.getPhoneNumber().equals(ph))
        );
        if (exists) {
            System.out.println(" User already exists with this email or phone.");
            return false;
        }

        // 6. Securely store password
        String hashed = PasswordUtils.hashPassword(pw);
        newUser.setHashedPassword(hashed);
        newUser.setPassword(null);

        // 7. Generate user ID if missing
        if (newUser.getUserId() == null || newUser.getUserId().trim().isEmpty()) {
            String nextId = "U" + String.format("%03d", userList.size() + 1);
            newUser.setUserId(nextId);
        }

        // 8. Save user
        userList.add(newUser);
        saveUserListToFile();
        return true;
    }
    public List<User> getAllUsers() {
        return new ArrayList<>(userList);
    }


    // ------------------- BOOKINGS -------------------
    public void fetchBookings() {
        if (currentUser == null) {
            System.out.println("Access denied. Please log in first.");
            return;
        }
        currentUser.printTickets();
    }

    public boolean cancelBooking(String bookingId) {
        if (currentUser == null) {
            System.out.println("No logged-in user.");
            return false;
        }
        if (bookingId == null || bookingId.trim().isEmpty()) {
            System.out.println("Booking ID cannot be null or empty.");
            return false;
        }

        // IMPORTANT: remove from REAL list, not the copied list returned by getBookings()
        boolean removed = currentUser.removeBookingById(bookingId.trim());

        if (removed) {
            // Update userList with modified currentUser
            final String id = currentUser.getUserId();
            userList = userList.stream()
                    .map(u -> u.getUserId().equals(id) ? currentUser : u)
                    .collect(Collectors.toList());

            saveUserListToFile();
            System.out.println("Booking with ID " + bookingId + " has been canceled.");
            return true;
        } else {
            System.out.println("No booking found with ID " + bookingId);
            return false;
        }
    }

    public boolean addBookingToCurrentUser(Booking booking) {
        if (currentUser == null) {
            System.out.println("No logged-in user.");
            return false;
        }
        if (booking == null) {
            System.out.println("Cannot add null booking.");
            return false;
        }
        currentUser.addBooking(booking);

        // Sync change with file
        final String id = currentUser.getUserId();
        userList = userList.stream()
                .map(u -> u.getUserId().equals(id) ? currentUser : u)
                .collect(Collectors.toList());

        saveUserListToFile();
        return true;
    }

    // ------------------- UTILITY -------------------
    public User getCurrentUser() { return currentUser; }

    public void logout() { currentUser = null; }
}
