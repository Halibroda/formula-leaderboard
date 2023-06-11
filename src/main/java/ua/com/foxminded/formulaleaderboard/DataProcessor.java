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
    
    public static List<Racer> sortByLapTime(List<Racer> racers) {
        boolean swapped;
        for (int i = 0; i < racers.size() - 1; i++) {
            swapped = false;
            for (int j = 0; j < racers.size() - i - 1; j++) {
                if (compareTime(racers.get(j).getLapTime(), racers.get(j + 1).getLapTime())) {
                    Racer temp = racers.get(j);
                    racers.set(j, racers.get(j + 1));
                    racers.set(j + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
        return racers;
    }
    
    private static boolean compareTime(Duration firstDuration, Duration secondDuration) {
        return firstDuration.compareTo(secondDuration) > 0;
    }
}
