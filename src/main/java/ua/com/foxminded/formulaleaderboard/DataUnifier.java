package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DataUnifier {
    
    private DataUnifier() {
        throw new IllegalStateException("Utility class");
      }
    
    public static Map<String, List<String>> unifyData() {
        return Collections.emptyMap();
    }
    
    public static Map<String, String> calculateTime(Map<String, List<String>> startTime, Map<String, List<String>> endTime) {
        Map<String, String> time = new HashMap<String, String>(); 
        for (Entry<String, List<String>> entry : startTime.entrySet()) {
            String abbreviation = entry.getKey();
            LocalTime start = LocalTime.parse(entry.getValue().get(1));
            LocalTime end = LocalTime.parse(endTime.get(abbreviation).get(1));
            Duration duration = Duration.between(start, end);
            time.put(abbreviation, String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60, duration.toMillis() % 1000));
        }
        return time;
    }
}
