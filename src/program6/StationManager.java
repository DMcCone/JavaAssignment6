package program6;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StationManager {
    private static final String STATIONS_FILE = "stations.txt";
    private List<RadioStation> stations;

    public StationManager() {
        stations = new ArrayList<>();
        loadStations();
    }

    private void loadStations() {
        File file = new File(STATIONS_FILE);
        if (!file.exists()) {
            // Create sample stations file
            try (PrintWriter pw = new PrintWriter(new FileWriter(STATIONS_FILE))) {
                pw.println("AM^kabc^Los Angeles");
                pw.println("AM^karn^Little Rock");
                pw.println("AM^wlac^Nashville");
                pw.println("AM^wls^Chicago");
                pw.println("AM^wpgp^Pittsburgh");
                pw.println("FM^karn^Little Rock");
                pw.println("FM^klal^Little Rock");
                pw.println("FM^kurb^Little Rock");
                pw.println("FM^wfan^New York");
                pw.println("FM^wkim^Memphis");
                pw.println("FM^wpze^Atlanta");
                pw.println("FM^kupd^Phoneix");
            } catch (IOException e) {
                System.err.println("Error creating stations file: " + e.getMessage());
            }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(STATIONS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\^");
                if (parts.length == 3) {
                    stations.add(new RadioStation(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading stations file: " + e.getMessage());
        }
    }

    public List<RadioStation> getAMStations() {
        List<RadioStation> amStations = new ArrayList<>();
        for (RadioStation station : stations) {
            if (station.getBand().equalsIgnoreCase("AM")) {
                amStations.add(station);
            }
        }
        return amStations;
    }

    public List<RadioStation> getFMStations() {
        List<RadioStation> fmStations = new ArrayList<>();
        for (RadioStation station : stations) {
            if (station.getBand().equalsIgnoreCase("FM")) {
                fmStations.add(station);
            }
        }
        return fmStations;
    }

    public List<RadioStation> getAllStations() {
        return new ArrayList<>(stations);
    }

    public boolean addStation(String band, String callLetters, String city) {
        // Add to list
        RadioStation newStation = new RadioStation(band, callLetters, city);
        stations.add(newStation);

        // Append to file
        try (PrintWriter pw = new PrintWriter(new FileWriter(STATIONS_FILE, true))) {
            pw.println(band + "^" + callLetters + "^" + city);
            return true;
        } catch (IOException e) {
            System.err.println("Error writing to stations file: " + e.getMessage());
            return false;
        }
    }
}
