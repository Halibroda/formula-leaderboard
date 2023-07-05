package ua.com.foxminded.formulaleaderboard;

import static ua.com.foxminded.formulaleaderboard.DataProcessor.calculateTime;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.normalizeData;

import java.io.IOException;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        FileReader reader = new FileReader();
        List<String> startTime;
        List<String> endTime;
        List<String> abbreviations;
        try {
            startTime = reader.readUsingStream("src/main/resources/start.log").collect(Collectors.toList());
            endTime = reader.readUsingStream("src/main/resources/end.log").collect(Collectors.toList());
            abbreviations = reader.readUsingStream("src/main/resources/abbreviations.txt").collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Map<String, Duration> lapDuration = calculateTime(normalizeData(startTime), normalizeData(endTime));
        Map<String, List<String>> racerNameCar = normalizeData(abbreviations);
        List<Racer> racers = lapDuration.entrySet().stream().map(entry -> {
            String abbreviation = entry.getKey();
            String name = racerNameCar.get(abbreviation).get(0);
            String car = racerNameCar.get(abbreviation).get(1);
            Duration lapTime = entry.getValue();
            return new Racer(abbreviation, name, car, lapTime);
        }).collect(Collectors.toList());
        RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();
        System.out.println(formatter
                .format(racers.stream().sorted(Comparator.comparing(Racer::getLapTime)).collect(Collectors.toList())));
    }
}
