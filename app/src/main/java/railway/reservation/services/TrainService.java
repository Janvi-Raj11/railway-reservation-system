package railway.reservation.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import railway.reservation.entities.Train;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainService {

    private static final String TRAIN_DATA_FILE =
            Paths.get(System.getProperty("user.dir"), "app", "data", "train_data.json").toString();
    private List<Train> trains = new ArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TrainService() throws IOException {
        loadTrainData();
    }

    /** Loads train data from JSON */
    private void loadTrainData() throws IOException {
        File file = new File(TRAIN_DATA_FILE);
        if (file.exists()) {
            this.trains = objectMapper.readValue(file, new TypeReference<List<Train>>() {});
        } else {
            this.trains = new ArrayList<>();
        }
    }

    /** Saves current train list to JSON */
    private void saveTrainData() {
        try {
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(TRAIN_DATA_FILE), trains);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Finds trains between two stations on a given day */
    public List<Train> findTrains(String source, String destination, String day, boolean onlyRunning) {
        return trains.stream()
                .filter(train -> isValidRoute(train, source, destination))
                .filter(train -> isTrainRunningOnDay(train, day))
                .filter(train -> !onlyRunning || train.isRunningStatus())
                .collect(Collectors.toList());
    }

    /** Add or update train */
    public void addOrUpdateTrain(Train train) {
        OptionalInt indexOpt = IntStream.range(0, trains.size())
                .filter(i -> trains.get(i).getTrainId().equalsIgnoreCase(train.getTrainId()))
                .findFirst();

        if (indexOpt.isPresent()) {
            trains.set(indexOpt.getAsInt(), train);
        } else {
            trains.add(train);
        }
        saveTrainData();
    }

    // ------------------- TRAIN SEARCH -------------------
    public List<Train> getTrains(String source, String destination) {
        if (source == null || destination == null || source.trim().isEmpty() || destination.trim().isEmpty()) {
            return Collections.emptyList(); // Better than new ArrayList<>() for empty
        }

        try {
            TrainService trainService = new TrainService();
            // Using findTrains with no day filter and including non-running trains
            return trainService.findTrains(source.trim(), destination.trim(), null, false);
        } catch (IOException e) {
            System.err.println("Error fetching trains: " + e.getMessage());
            return Collections.emptyList();
        }
    }


    /** Validates route (source before destination) */
    private boolean isValidRoute(Train train, String source, String destination) {
        List<String> stations = train.getStationList();

        // Convert both lists & inputs to lowercase for case-insensitive matching
        int sourceIndex = IntStream.range(0, stations.size())
                .filter(i -> stations.get(i).equalsIgnoreCase(source))
                .findFirst()
                .orElse(-1);

        int destIndex = IntStream.range(0, stations.size())
                .filter(i -> stations.get(i).equalsIgnoreCase(destination))
                .findFirst()
                .orElse(-1);

        return sourceIndex != -1 && destIndex != -1 && sourceIndex < destIndex;
    }


    /** Checks if train runs on a given day */
    private boolean isTrainRunningOnDay(Train train, String day) {
        if (day == null || day.trim().isEmpty()) return true;
        return train.getOperatingDays().stream().anyMatch(d -> d.equalsIgnoreCase(day));
    }

    /** Returns all trains */
    public List<Train> getAllTrains() { return new ArrayList<>(trains); }
}
