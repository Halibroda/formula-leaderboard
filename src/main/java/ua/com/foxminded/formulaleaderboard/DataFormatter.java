package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class DataFormatter {
    
    private DataFormatter() {
        throw new IllegalStateException("Utility class");
      }

    
    public static String format(List<String> sortedRasers, Map<String, Duration> lapDuration,
            Map<String, List<String>> racers) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < sortedRasers.size(); i++) {
            if (i == 15) {
                result.append("---------------------------------------");
                result.append(System.lineSeparator());
            }
            int number = i + 1;
            Duration duration = lapDuration.get(sortedRasers.get(i));
            result.append(Integer.toString(number));
            result.append(". ");
            result.append(racers.get(sortedRasers.get(i)).get(0));
            result.append("  |");
            result.append(racers.get(sortedRasers.get(i)).get(1));
            result.append("  |");
            result.append(String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60, duration.toMillis() % 1000));
            result.append(System.lineSeparator());
        }
        return result.toString();
    }
}
