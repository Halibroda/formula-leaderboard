package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DataProcessor {

    private DataProcessor() {
        throw new IllegalStateException("Utility class");
    }

    public static Map<String, Duration> calculateTime(Map<String, List<String>> startTime,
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
}
