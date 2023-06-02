package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DataProcessor {
    
    private DataProcessor() {
        throw new IllegalStateException("Utility class");
      }
    
    public static Map<String, Duration> calculateTime(Map<String, List<String>> startTime, Map<String, List<String>> endTime) {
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
    
    public static List<String> sortLapTime(Map<String, Duration> lapTimes) {
        List<String> sortedAbbreviation = new ArrayList<>();
        boolean swapped;
        for (String abbreviation : lapTimes.keySet()) {
            sortedAbbreviation.add(abbreviation);
        }
        for (int i = 0; i < sortedAbbreviation.size() - 1; i++) {
            swapped = false;
            for (int j = 0; j < sortedAbbreviation.size() - i - 1; j++) {
                if (compareTime(lapTimes.get(sortedAbbreviation.get(j)), lapTimes.get(sortedAbbreviation.get(j + 1)))) {
                    String temp = sortedAbbreviation.get(j);
                    sortedAbbreviation.set(j, sortedAbbreviation.get(j + 1));
                    sortedAbbreviation.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
        return sortedAbbreviation;
    }
    
    private static boolean compareTime(Duration firstDuration, Duration secondDuration) {
        return firstDuration.compareTo(secondDuration) > 0;
    }
}
