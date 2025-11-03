package program6;

public class RadioStation {
    private String band;
    private String callLetters;
    private String city;

    public RadioStation(String band, String callLetters, String city) {
        this.band = band;
        this.callLetters = callLetters;
        this.city = city;
    }

    public String getBand() {
        return band;
    }

    public String getCallLetters() {
        return callLetters;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return band + " - " + callLetters + " - " + city;
    }
}