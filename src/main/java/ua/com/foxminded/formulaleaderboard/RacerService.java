package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RacerService {
    
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd_HH:mm:ss.SSS";

    private FileReader reader;

    public RacerService(FileReader reader) {
        this.reader = reader;
    }

    public List<Racer> getRacers(String startFileName, String endFileName, String abbreviationsFileName)
            throws FileNotFoundException {
        Map<String, LocalDateTime> abbreviationToStartTimes = parseLapTime(reader.readAsStream(startFileName));
        Map<String, LocalDateTime> abbreviationToEndTimes = parseLapTime(reader.readAsStream(endFileName));
        return reader.readAsStream(abbreviationsFileName)
                .map(line -> Arrays.stream(line.split("_")).collect(Collectors.toList()))
                .map(racersAbbreviationNameCar -> {
                    String abbreviation = racersAbbreviationNameCar.get(0);
                    String name = racersAbbreviationNameCar.get(1);
                    String car = racersAbbreviationNameCar.get(2);
                    Duration lapTime = Duration.between(abbreviationToStartTimes.get(abbreviation),
                            abbreviationToEndTimes.get(abbreviation));
                    return new Racer(abbreviation, name, car, lapTime);
                })
                .collect(Collectors.toList());

    }

    private static Map<String, LocalDateTime> parseLapTime(Stream<String> lines) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(DATE_TIME_FORMAT);
        return lines.collect(Collectors.toMap(line -> line.substring(0, 3),
                line -> LocalDateTime.parse(line.substring(3), formatter)));
    }
}
