package ua.com.foxminded.formulaleaderboard;

import java.util.Collections;
import java.util.List;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.getMaxNameLength;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.getMaxCarLength;

public class RacersLeaderboardFormatter {

    private static final String HYPHEN = "-";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(List<Racer> racers) {
        StringBuilder result = new StringBuilder();
        String lineFormat = "%-" + Integer.toString(racers.size()).length() + "s. %-" + getMaxNameLength(racers)
                + "s|%-" + getMaxCarLength(racers) + "s|%02d:%02d.%02d" + NEW_LINE;
        int dividingLineIndex = 15;
        for (int i = 0; i < racers.size(); i++) {
            if (i == dividingLineIndex) {
                int hyphenLineFixIndex = 2;
                int lineLength = result.length() / dividingLineIndex - hyphenLineFixIndex;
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

    public String format(List<Racer> racers, int dividingLineIndex) {
        if (dividingLineIndex < 1) {
            throw new IllegalArgumentException("dividingLineIndex must be greater than 0");
        }
        StringBuilder result = new StringBuilder();
        String lineFormat = "%-" + Integer.toString(racers.size()).length() + "s. %-" + getMaxNameLength(racers)
                + "s|%-" + getMaxCarLength(racers) + "s|%02d:%02d.%02d" + NEW_LINE;
        for (int i = 0; i < racers.size(); i++) {
            if (i == dividingLineIndex) {
                int hyphenLineFixIndex = 2;
                int lineLength = result.length() / dividingLineIndex - hyphenLineFixIndex;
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
}
