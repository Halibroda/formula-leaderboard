package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class RacerService {
    private FileReader reader;

    public RacerService(FileReader reader) {
        this.reader = reader;
    }

    public List<Racer> getRacers(String startFilePath, String endFilePath, String abbreviationsFilePath) {
        List<String> startTime;
        List<String> endTime;
        List<String> abbreviations;
        startTime = reader.readUsingStream(startFilePath).collect(Collectors.toList());
        endTime = reader.readUsingStream(endFilePath).collect(Collectors.toList());
        abbreviations = reader.readUsingStream(abbreviationsFilePath).collect(Collectors.toList());
        Map<String, Duration> lapDuration = DataProcessor.calculateTime(DataProcessor.normalizeData(startTime),
                DataProcessor.normalizeData(endTime));
        Map<String, List<String>> racerNameCar = DataProcessor.normalizeData(abbreviations);
        return DataProcessor.composeData(lapDuration, racerNameCar);
    }
}
