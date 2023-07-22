package ua.com.foxminded.formulaleaderboard;

import java.util.Collections;
import java.util.List;
import java.util.function.ToIntFunction;

public class RacersLeaderboardFormatter {

    private static final String HYPHEN = "-";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(List<Racer> racers) {
        StringBuilder result = new StringBuilder();
        String lineFormat = "%-" + Integer.toString(racers.size()).length() + "s. %-"
                + getMaxPropertyLength(racers,
                        r -> r.getName().length() + Integer.toString(racers.indexOf(r) + 1).length() - 1)
                + "s|%-" + getMaxPropertyLength(racers, r -> r.getCar().length()) + "s|%02d:%02d.%02d" + NEW_LINE;
        int eliminatedCarsIndex = 15;
        int lengthOfLine = 0;
        for (int i = 0; i < racers.size(); i++) {
            if (i == 1) {
                lengthOfLine = result.length() - 1;
            }
            if (i == eliminatedCarsIndex) {
                int lineLength = lengthOfLine;
                result.append(String.join("", Collections.nCopies(lineLength, HYPHEN)));
                result.append(NEW_LINE);
            }
            Racer racer = racers.get(i);
            result.append(String.format(lineFormat, i + 1, racer.getName(), racer.getCar(),
                    racer.getLapTime().toMinutes() % 60, racer.getLapTime().getSeconds() % 60,
                    racer.getLapTime().toMillis() % 1000));
        }
        return result.toString();
    }

    public String format(List<Racer> racers, int eliminatedCarsIndex) {
        if (eliminatedCarsIndex < 1) {
            throw new IllegalArgumentException("dividingLineIndex must be greater than 0");
        }
        StringBuilder result = new StringBuilder();
        String lineFormat = "%-" + Integer.toString(racers.size()).length() + "s. %-"
                + getMaxPropertyLength(racers,
                        r -> r.getName().length() + Integer.toString(racers.indexOf(r) + 1).length() - 1)
                + "s|%-" + getMaxPropertyLength(racers, r -> r.getCar().length()) + "s|%02d:%02d.%02d" + NEW_LINE;
        int lengthOfLine = 0;
        for (int i = 0; i < racers.size(); i++) {
            if (i == 1) {
                lengthOfLine = result.length() - 1;
            }
            if (i == eliminatedCarsIndex) {
                int lineLength = lengthOfLine;
                result.append(String.join("", Collections.nCopies(lineLength, HYPHEN)));
                result.append(NEW_LINE);
            }
            Racer racer = racers.get(i);
            result.append(String.format(lineFormat, i + 1, racer.getName(), racer.getCar(),
                    racer.getLapTime().toMinutes() % 60, racer.getLapTime().getSeconds() % 60,
                    racer.getLapTime().toMillis() % 1000));
        }
        return result.toString();
    }

    private static <T> int getMaxPropertyLength(List<T> objects, ToIntFunction<T> propertyExtractor) {
        return objects.stream().mapToInt(propertyExtractor).max().orElse(0);
    }
}
