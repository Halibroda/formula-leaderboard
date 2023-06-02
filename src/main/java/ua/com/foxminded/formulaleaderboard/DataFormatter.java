package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class DataFormatter {

    private static final String WHITESPACE = " ";
    private static final String HYPHEN_LINE = "-------------------------------------------------------";
    private static final String VERTICAL_BAR = "|";
    private static final String DOT = ".";
    private static final String NEW_LINE = System.lineSeparator();
    
    private DataFormatter() {
        throw new IllegalStateException("Utility class");
      }

    
    public static String format(List<String> sortedRasers, Map<String, Duration> lapDuration,
            Map<String, List<String>> racers) {
        StringBuilder result = new StringBuilder();
        int nameRetreat = calculateMaxLength(racers, 0) + 1 + DOT.length() + WHITESPACE.length();
        int carRetreat = calculateMaxLength(racers, 1) + 1;
        int linePoint = 0;
        for (int i = 0; i < sortedRasers.size(); i++) {
            if (i == 15) {
                result.append(HYPHEN_LINE);
                result.append(NEW_LINE);
            }
            int number = i + 1;
            Duration duration = lapDuration.get(sortedRasers.get(i));
            result.append(Integer.toString(number));
            result.append(DOT + WHITESPACE);
            result.append(racers.get(sortedRasers.get(i)).get(0));
            linePoint += Integer.toString(number).length();
            linePoint += 2;
            linePoint += racers.get(sortedRasers.get(i)).get(0).length();
            for (int j = 0; j < nameRetreat - linePoint; j++) {
                result.append(WHITESPACE);
            }
            linePoint = 0;
            result.append(VERTICAL_BAR);
            linePoint++;
            result.append(racers.get(sortedRasers.get(i)).get(1));
            linePoint += racers.get(sortedRasers.get(i)).get(1).length();
            for (int j = 0; j < carRetreat - linePoint; j++) {
                result.append(WHITESPACE);
            }
            result.append(VERTICAL_BAR);
            result.append(String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60, duration.toMillis() % 1000));
            result.append(NEW_LINE);
            linePoint = 0;
        }
        return result.toString();
    }


    private static int calculateMaxLength(Map<String, List<String>> racers, int index) {
        int maxLength = 0; 
        for (Entry<String, List<String>> entry : racers.entrySet()) {
            if (entry.getValue().get(index).length() > maxLength) {
                maxLength = entry.getValue().get(index).length();
            }
        }
        return maxLength;
    }
}
