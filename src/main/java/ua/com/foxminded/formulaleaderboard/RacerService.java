package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class RacerService {

    private FileReader reader;

    public RacerService(FileReader reader) {
        this.reader = reader;
    }

    public List<Racer> getRacers(String startFileName, String endFileName, String abbreviationsFileName)
            throws FileNotFoundException {
        Map<String, Duration> lapDuration = calculateTime(
                normalizeData(reader.readAsStream(startFileName).collect(Collectors.toList())),
                normalizeData(reader.readAsStream(endFileName).collect(Collectors.toList())));
        Map<String, List<String>> racerNameCar = normalizeData(
                reader.readAsStream(abbreviationsFileName).collect(Collectors.toList()));
        return sortRacersByLapTime(lapDuration.entrySet().stream().map(entry -> {
            String abbreviation = entry.getKey();
            String name = racerNameCar.get(abbreviation).get(0);
            String car = racerNameCar.get(abbreviation).get(1);
            Duration lapTime = entry.getValue();
            return new Racer(abbreviation, name, car, lapTime);
        }).collect(Collectors.toList()));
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

    private static Map<String, List<String>> normalizeData(List<String> list) {
        Map<String, List<String>> data = new HashMap<>();
        for (String line : list) {
            List<String> lineData = new ArrayList<>();
            String abbreviation = line.substring(0, 3);
            line = line.substring(3);
            String[] splitedLine = line.split("_");
            for (String word : splitedLine) {
                if (!"".equals(word)) {
                    lineData.add(word);
                }
            }
            data.put(abbreviation, lineData);
        }
        return data;
    }
    
    private static List<Racer> sortRacersByLapTime(List<Racer> racers) {
        return racers.stream().sorted(Comparator.comparing(Racer::getLapTime)).collect(Collectors.toList());
    }
}
