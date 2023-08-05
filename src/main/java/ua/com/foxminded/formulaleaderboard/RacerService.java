package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
                normalizeData(reader.readAsStream(startFileName)), normalizeData(reader.readAsStream(endFileName)));
        Map<String, List<String>> abbreviationToRacerNameCar = normalizeData(
                reader.readAsStream(abbreviationsFileName));
        return abbreviationToLapDuration.entrySet().stream().map(entry -> {
            String abbreviation = entry.getKey();
            String name = abbreviationToRacerNameCar.get(abbreviation).get(0);
            String car = abbreviationToRacerNameCar.get(abbreviation).get(1);
            Duration lapTime = entry.getValue();
            return new Racer(abbreviation, name, car, lapTime);
        }).collect(Collectors.toList());
    }

    private static Map<String, Duration> calculateTime(Map<String, List<String>> startTime,
            Map<String, List<String>> endTime) {
        Map<String, Duration> time = new HashMap<>();
        for (Entry<String, List<String>> entry : startTime.entrySet()) {
            String abbreviation = entry.getKey();
            LocalTime start = LocalTime.parse(entry.getValue().get(1));
            LocalTime end = LocalTime.parse(endTime.get(abbreviation).get(1));
            Duration lapTime = Duration.between(start, end);
            time.put(abbreviation, lapTime);
        }
        return time;
    }

    private static Map<String, List<String>> normalizeData(Stream<String> stream) {
        return stream.collect(Collectors.toMap(
                line -> line.substring(0, 3), line -> Arrays.stream(line.substring(3).split("_"))
                        .filter(word -> !"".equals(word)).collect(Collectors.toList()),
                (list1, list2) -> list1, LinkedHashMap::new));
    }
}
