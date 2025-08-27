package railway.reservation.entities;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class User {

    private String userId;
    private String name;
    private String email;
    private String phoneNumber;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private String hashedPassword;
    private String gender;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    private String address;

    private List<Booking> bookings = new ArrayList<>();

    private int loyaltyPoints;
    private String role;
    private String accountStatus;

    public User() {}

    public User(String userId, String name, String email, String phoneNumber,
                String password, String hashedPassword, String gender,
                LocalDate dateOfBirth, String address, List<Booking> bookings,
                int loyaltyPoints, String role, String accountStatus) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.password = password; // will not be persisted due to WRITE_ONLY
        this.hashedPassword = hashedPassword;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        if (bookings != null) {
            this.bookings = new ArrayList<>(bookings);
        }
        this.loyaltyPoints = loyaltyPoints;
        this.role = role;
        this.accountStatus = accountStatus;
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getPassword() { return password; }
    public String getHashedPassword() { return hashedPassword; }
    public String getGender() { return gender; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getAddress() { return address; }
    public List<Booking> getBookings() { return new ArrayList<>(bookings); }
    public int getLoyaltyPoints() { return loyaltyPoints; }
    public String getRole() { return role; }
    public String getAccountStatus() { return accountStatus; }

    // Setters
    public void setUserId(String userId) { this.userId = userId; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setPassword(String password) { this.password = password; }
    public void setHashedPassword(String hashedPassword) { this.hashedPassword = hashedPassword; }
    public void setGender(String gender) { this.gender = gender; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public void setAddress(String address) { this.address = address; }
    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings != null ? new ArrayList<>(bookings) : new ArrayList<>();
    }
    public void setRole(String role) { this.role = role; }
    public void setAccountStatus(String accountStatus) { this.accountStatus = accountStatus; }
    public void setLoyaltyPoints(int loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }

    // Business methods
    public void addBooking(Booking booking) {
        if (booking != null) {
            bookings.add(booking);
        }
    }

    public boolean removeBookingById(String bookingId) {
        if (bookingId == null) return false;
        return bookings.removeIf(b -> bookingId.equals(b.getBookingId()));
    }

    public void printTickets() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        bookings.forEach(System.out::println);// this will now call your nice toString()
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", gender='" + gender + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", address='" + address + '\'' +
                ", bookingsCount=" + bookings.size() +
                ", loyaltyPoints=" + loyaltyPoints +
                ", role='" + role + '\'' +
                ", accountStatus='" + accountStatus + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User)) return false;
        User user = (User) o;
        return Objects.equals(userId, user.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId);
    }
}
