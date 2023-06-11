package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;

public class Racer {

    private String abbreviation;
    private String name;
    private String car;
    private Duration lapTime;

    public Racer(String abbreviation, String name, String car, Duration lapTime) {
        this.abbreviation = abbreviation;
        this.name = name;
        this.car = car;
        this.lapTime = lapTime;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCar() {
        return car;
    }

    public void setCar(String car) {
        this.car = car;
    }

    public Duration getLapTime() {
        return lapTime;
    }

    public void setLapTime(Duration lapTime) {
        this.lapTime = lapTime;
    }
}
