package ua.com.foxminded.formulaleaderboard;

import static ua.com.foxminded.formulaleaderboard.DataFormatter.format;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.calculateTime;
import static ua.com.foxminded.formulaleaderboard.DataReader.readFile;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        try {
            List<Racer> racers = new ArrayList<>();
            Map<String, Duration> lapDuration = calculateTime(readFile("src/main/resources/start.log"),
                    readFile("src/main/resources/end.log"));
            Map<String, List<String>> racerNameCar = readFile("src/main/resources/abbreviations.txt");
            for (Entry<String, Duration> entry : lapDuration.entrySet()) {
                String abbreviation = entry.getKey();
                String name = racerNameCar.get(abbreviation).get(0);
                String car = racerNameCar.get(abbreviation).get(1);
                Duration lapTime = entry.getValue();
                racers.add(new Racer(abbreviation, name, car, lapTime));
            }
            System.out.println(format(
                    racers.stream().sorted(Comparator.comparing(Racer::getLapTime)).collect(Collectors.toList())));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
