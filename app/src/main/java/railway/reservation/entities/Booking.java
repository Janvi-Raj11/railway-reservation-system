package railway.reservation.entities;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Booking {

    private String bookingId;
    private String trainId;
    private String userId;

    private String passengerName;
    private int passengerAge;
    private String passengerGender;

    private String sourceStation;
    private String destinationStation;
    private String seatNumber;
    private String coach;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate travelDate;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime departureTime;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime arrivalTime;

    private double fare;
    private String bookingStatus;
    private String paymentMode;
    private String paymentStatus;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime bookingDate;

    public Booking() {}

    public Booking(String bookingId, String trainId, String userId, String passengerName, int passengerAge,
                   String passengerGender, String sourceStation, String destinationStation,
                   String seatNumber, String coach, LocalDate travelDate,
                   LocalDateTime departureTime, LocalDateTime arrivalTime,
                   double fare, String bookingStatus, String paymentMode,
                   String paymentStatus, LocalDateTime bookingDate) {
        this.bookingId = bookingId;
        this.trainId = trainId;
        this.userId = userId;
        this.passengerName = passengerName;
        this.passengerAge = passengerAge;
        this.passengerGender = passengerGender;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.seatNumber = seatNumber;
        this.coach = coach;
        this.travelDate = travelDate;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.fare = fare;
        this.bookingStatus = bookingStatus;
        this.paymentMode = paymentMode;
        this.paymentStatus = paymentStatus;
        this.bookingDate = bookingDate;
    }

    // Getters & Setters
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }
    public String getTrainId() { return trainId; }
    public void setTrainId(String trainId) { this.trainId = trainId; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getPassengerName() { return passengerName; }
    public void setPassengerName(String passengerName) { this.passengerName = passengerName; }
    public int getPassengerAge() { return passengerAge; }
    public void setPassengerAge(int passengerAge) { this.passengerAge = passengerAge; }
    public String getPassengerGender() { return passengerGender; }
    public void setPassengerGender(String passengerGender) { this.passengerGender = passengerGender; }
    public String getSourceStation() { return sourceStation; }
    public void setSourceStation(String sourceStation) { this.sourceStation = sourceStation; }
    public String getDestinationStation() { return destinationStation; }
    public void setDestinationStation(String destinationStation) { this.destinationStation = destinationStation; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public String getCoach() { return coach; }
    public void setCoach(String coach) { this.coach = coach; }
    public LocalDate getTravelDate() { return travelDate; }
    public void setTravelDate(LocalDate travelDate) { this.travelDate = travelDate; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public void setDepartureTime(LocalDateTime departureTime) { this.departureTime = departureTime; }
    public LocalDateTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalDateTime arrivalTime) { this.arrivalTime = arrivalTime; }
    public double getFare() { return fare; }
    public void setFare(double fare) { this.fare = fare; }
    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }
    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public LocalDateTime getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDateTime bookingDate) { this.bookingDate = bookingDate; }

    @Override
    public String toString() {
        return  "========== TRAIN TICKET ==========\n" +
                "Booking ID : " + bookingId + "\n" +
                "Passenger  : " + passengerName + "\n" +
                "Seat       : " + seatNumber + " (" + coach + ")\n" +
                "From       : " + sourceStation + "\n" +
                "To         : " + destinationStation + "\n" +
                "Date       : " + travelDate + "\n" +
                "Departure  : " + departureTime + "\n" +
                "Arrival    : " + arrivalTime + "\n" +
                "Fare       : ₹" + fare + "\n" +
                "Status     : " + bookingStatus + "\n" +
                "Booked On  : " + bookingDate + "\n" +
                "=================================";
    }


}
