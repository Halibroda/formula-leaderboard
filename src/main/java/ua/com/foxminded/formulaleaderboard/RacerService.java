package ua.com.foxminded.formulaleaderboard;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RacerService {

    private static final DateTimeFormatter DATE_TIME_PATTERN = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss.SSS");

    private FileReader reader;

    public RacerService(FileReader reader) {
        this.reader = reader;
    }

    public List<Racer> getRacers(String startFileName, String endFileName, String abbreviationsFileName)
            throws FileNotFoundException {
        Map<String, LocalDateTime> startTimes = parseLapTime(reader.readAsStream(startFileName));
        Map<String, LocalDateTime> endTimes = parseLapTime(reader.readAsStream(endFileName));
        return reader.readAsStream(abbreviationsFileName).map(line -> line.split("_"))
                .map(abbreviationNameCar -> new Racer(abbreviationNameCar[0], abbreviationNameCar[1],
                        abbreviationNameCar[2], Duration.between(startTimes.get(abbreviationNameCar[0]),
                                endTimes.get(abbreviationNameCar[0]))))
                .collect(Collectors.toList());

    }

    private static Map<String, LocalDateTime> parseLapTime(Stream<String> lines) {
        return lines.collect(Collectors.toMap(line -> line.substring(0, 3),
                line -> LocalDateTime.parse(line.substring(3), DATE_TIME_PATTERN)));
    }
}
