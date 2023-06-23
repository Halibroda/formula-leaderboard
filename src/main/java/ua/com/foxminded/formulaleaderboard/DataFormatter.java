package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DataFormatter {

    private static final String WHITESPACE = " ";
    private static final String HYPHEN_LINE = "-------------------------------------------------------";
    private static final String VERTICAL_BAR = "|";
    private static final String DOT = ".";
    private static final String NEW_LINE = System.lineSeparator();

    private DataFormatter() {
        throw new IllegalStateException("Utility class");
    }

    public static String format(List<Racer> racers) {
        StringBuilder result = new StringBuilder();
        List<String> names = new ArrayList<>();
        List<String> cars = new ArrayList<>();
        for (Racer racer : racers) {
            names.add(racer.getName());
            cars.add(racer.getCar());
        }
        int nameRetreat = names.stream().collect(Collectors.summarizingInt(String::length)).getMax() + 1 + DOT.length()
                + WHITESPACE.length();
        int carRetreat = cars.stream().collect(Collectors.summarizingInt(String::length)).getMax() + 1;
        int linePoint = 0;
        for (int i = 0; i < racers.size(); i++) {
            if (i == 15) {
                result.append(HYPHEN_LINE);
                result.append(NEW_LINE);
            }
            int number = i + 1;
            Duration duration = racers.get(i).getLapTime();
            result.append(Integer.toString(number));
            result.append(DOT + WHITESPACE);
            result.append(racers.get(i).getName());
            linePoint += Integer.toString(number).length();
            linePoint += 2;
            linePoint += racers.get(i).getName().length();
            for (int j = 0; j < nameRetreat - linePoint; j++) {
                result.append(WHITESPACE);
            }
            linePoint = 0;
            result.append(VERTICAL_BAR);
            linePoint++;
            result.append(racers.get(i).getCar());
            linePoint += racers.get(i).getCar().length();
            for (int j = 0; j < carRetreat - linePoint; j++) {
                result.append(WHITESPACE);
            }
            result.append(VERTICAL_BAR);
            result.append(String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60,
                    duration.toMillis() % 1000));
            result.append(NEW_LINE);
            linePoint = 0;
        }
        return result.toString();
    }
}
