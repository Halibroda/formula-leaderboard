package ua.com.foxminded.formulaleaderboard;

import static ua.com.foxminded.formulaleaderboard.DataProcessor.calculateTime;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.normalizeData;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Racer> racers = new ArrayList<>();
        Map<String, Duration> lapDuration = new HashMap<>();
        Map<String, List<String>> racerNameCar = new HashMap<>();
        FileReader reader = new FileReader();
        try {
            lapDuration = calculateTime(normalizeData(reader.readUsingStream("src/main/resources/start.log")),
                    normalizeData(reader.readUsingStream("src/main/resources/end.log")));
            racerNameCar = normalizeData(reader.readUsingStream("src/main/resources/abbreviations.txt"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (Entry<String, Duration> entry : lapDuration.entrySet()) {
            String abbreviation = entry.getKey();
            String name = racerNameCar.get(abbreviation).get(0);
            String car = racerNameCar.get(abbreviation).get(1);
            Duration lapTime = entry.getValue();
            racers.add(new Racer(abbreviation, name, car, lapTime));
        }
        RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();
        System.out.println(formatter
                .format(racers.stream().sorted(Comparator.comparing(Racer::getLapTime)).collect(Collectors.toList())));
    }
}
