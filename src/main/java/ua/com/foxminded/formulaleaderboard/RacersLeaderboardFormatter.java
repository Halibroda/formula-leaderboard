package ua.com.foxminded.formulaleaderboard;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RacersLeaderboardFormatter {

    private static final String HYPHEN = "-";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(List<Racer> racers, int qualifiedRacersIndex) {
        List<Racer> sortedRacers = sortRacersByLapTime(racers);
        if (qualifiedRacersIndex < 1) {
            throw new IllegalArgumentException("dividingLineIndex must be greater than 0");
        }
        StringBuilder result = new StringBuilder();
        String formatPattern = "%-" + Integer.toString(sortedRacers.size()).length() + "s. %-"
                + getMaxPropertyLength(sortedRacers, Racer::getName) + "s|%-"
                + getMaxPropertyLength(sortedRacers, Racer::getCar) + "s|%02d:%02d.%02d" + NEW_LINE;
        for (int i = 0; i < sortedRacers.size(); i++) {
            Racer racer = sortedRacers.get(i);
            String formattedRacer = String.format(formatPattern, i + 1, racer.getName(), racer.getCar(),
                    racer.getLapTime().toMinutes() % 60, racer.getLapTime().getSeconds() % 60,
                    racer.getLapTime().toMillis() % 1000);
            if (i == qualifiedRacersIndex) {
                result.append(String.join("", Collections.nCopies(formattedRacer.length() - 1, HYPHEN)));
                result.append(NEW_LINE);
            }
            result.append(formattedRacer);
        }
        return result.toString();
    }

    private static <Racers> int getMaxPropertyLength(List<Racers> objects, Function<Racers, String> fieldExtractor) {
        return objects.stream().mapToInt(object -> String.valueOf(fieldExtractor.apply(object)).length()).max()
                .orElse(0);
    }

    private static List<Racer> sortRacersByLapTime(List<Racer> racers) {
        return racers.stream().sorted(Comparator.comparing(Racer::getLapTime)).collect(Collectors.toList());
    }
}
