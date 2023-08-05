package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RacerService {

    private FileReader reader;

    public RacerService(FileReader reader) {
        this.reader = reader;
    }

    public List<Racer> getRacers(String startFileName, String endFileName, String abbreviationsFileName)
            throws FileNotFoundException {
        Map<String, Duration> abbreviationToLapDuration = calculateTime(
                parseLapTime(reader.readAsStream(startFileName)), parseLapTime(reader.readAsStream(endFileName)));
        Map<String, List<String>> abbreviationToRacerNameCar = reader.readAsStream(abbreviationsFileName)
                .map(line -> Arrays.stream(line.split("_")).collect(Collectors.toList()))
                .collect(Collectors.toMap(list -> list.get(0), list -> list.subList(1, 3)));
        return abbreviationToLapDuration.entrySet().stream().map(entry -> {
            String abbreviation = entry.getKey();
            String name = abbreviationToRacerNameCar.get(abbreviation).get(0);
            String car = abbreviationToRacerNameCar.get(abbreviation).get(1);
            Duration lapTime = entry.getValue();
            return new Racer(abbreviation, name, car, lapTime);
        }).collect(Collectors.toList());
    }

    private static Map<String, Duration> calculateTime(Map<String, LocalTime> startTime,
            Map<String, LocalTime> endTime) {
        Map<String, Duration> time = new HashMap<>();
        for (Entry<String, LocalTime> entry : startTime.entrySet()) {
            String abbreviation = entry.getKey();
            LocalTime start = entry.getValue();
            LocalTime end = endTime.get(abbreviation);
            Duration lapTime = Duration.between(start, end);
            time.put(abbreviation, lapTime);
        }
        return time;
    }

    private static Map<String, LocalTime> parseLapTime(Stream<String> lines) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
        return lines.collect(Collectors.toMap(line -> line.substring(0, 3),
                line -> LocalTime.parse(line.substring(3).split("_")[1], formatter)));
    }
}
