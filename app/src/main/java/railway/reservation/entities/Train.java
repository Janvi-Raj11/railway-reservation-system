package railway.reservation.entities;

import java.io.Serializable;
import java.util.*;


public class Train implements Serializable {

    private static final long serialVersionUID = 1L;

    // Identification
    private String trainId;
    private String trainNumber;
    private String trainName;

    // Route
    private String sourceStation;
    private String destinationStation;
    private List<String> stationList;
    private Map<String, String> schedule;

    // Seating
    private int totalSeats;
    private int availableSeats;
    private Map<String, Boolean> seatLayout;

    // Train details
    private String trainType;
    private String coachType;
    private double ticketPrice;

    private boolean runningStatus;
    private List<String> operatingDays;

    // Default constructor (required for JSON deserialization)
    public Train() {
        this.stationList = new ArrayList<>();
        this.schedule = new HashMap<>();
        this.seatLayout = new HashMap<>();
        this.operatingDays = new ArrayList<>();
    }

    public Train(String trainId, String trainNumber, String trainName,
                 String sourceStation, String destinationStation, List<String> stationList,
                 Map<String, String> schedule, int totalSeats, int availableSeats,
                 Map<String, Boolean> seatLayout, String trainType, String coachType,
                 double ticketPrice, boolean runningStatus, List<String> operatingDays) {

        this.trainId = trainId;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.sourceStation = sourceStation;
        this.destinationStation = destinationStation;
        this.stationList = stationList != null ? new ArrayList<>(stationList) : new ArrayList<>();
        this.schedule = schedule != null ? new HashMap<>(schedule) : new HashMap<>();
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.seatLayout = seatLayout != null ? new HashMap<>(seatLayout) : new HashMap<>();
        this.trainType = trainType;
        this.coachType = coachType;
        this.ticketPrice = ticketPrice;
        this.runningStatus = runningStatus;
        this.operatingDays = operatingDays != null ? new ArrayList<>(operatingDays) : new ArrayList<>();
    }

    // Getters & Setters
    public String getTrainId() { return trainId; }
    public void setTrainId(String trainId) { this.trainId = trainId; }

    public String getTrainNumber() { return trainNumber; }
    public void setTrainNumber(String trainNumber) { this.trainNumber = trainNumber; }

    public String getTrainName() { return trainName; }
    public void setTrainName(String trainName) { this.trainName = trainName; }

    public String getSourceStation() { return sourceStation; }
    public void setSourceStation(String sourceStation) { this.sourceStation = sourceStation; }

    public String getDestinationStation() { return destinationStation; }
    public void setDestinationStation(String destinationStation) { this.destinationStation = destinationStation; }

    public List<String> getStationList() { return new ArrayList<>(stationList); }
    public void setStationList(List<String> stationList) {
        this.stationList = stationList != null ? new ArrayList<>(stationList) : new ArrayList<>();
    }

    public Map<String, String> getSchedule() { return new HashMap<>(schedule); }
    public void setSchedule(Map<String, String> schedule) {
        this.schedule = schedule != null ? new HashMap<>(schedule) : new HashMap<>();
    }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public int getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(int availableSeats) { this.availableSeats = availableSeats; }

    public Map<String, Boolean> getSeatLayout() { return new HashMap<>(seatLayout); }
    public void setSeatLayout(Map<String, Boolean> seatLayout) {
        this.seatLayout = seatLayout != null ? new HashMap<>(seatLayout) : new HashMap<>();
    }

    public String getTrainType() { return trainType; }
    public void setTrainType(String trainType) { this.trainType = trainType; }

    public String getCoachType() { return coachType; }
    public void setCoachType(String coachType) { this.coachType = coachType; }

    public double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }

    public boolean isRunningStatus() { return runningStatus; }
    public void setRunningStatus(boolean runningStatus) { this.runningStatus = runningStatus; }

    public List<String> getOperatingDays() { return new ArrayList<>(operatingDays); }
    public void setOperatingDays(List<String> operatingDays) {
        this.operatingDays = operatingDays != null ? new ArrayList<>(operatingDays) : new ArrayList<>();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Train)) return false;
        Train other = (Train) obj;
        return Objects.equals(trainId, other.trainId);
    }

    @Override
    public int hashCode() { return Objects.hash(trainId); }

    @Override
    public String toString() {
        return String.format("Train[%s - %s (%s)] %s -> %s | Seats: %d/%d | ₹%.2f | Running: %s",
                trainNumber, trainName, trainType,
                sourceStation, destinationStation,
                availableSeats, totalSeats,
                ticketPrice, runningStatus ? "Yes" : "No");
    }
}
