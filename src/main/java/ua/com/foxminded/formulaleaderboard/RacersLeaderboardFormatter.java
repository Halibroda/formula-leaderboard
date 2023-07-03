package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class RacersLeaderboardFormatter {

    private static final String WHITESPACE = " ";
    private static final String HYPHEN = "-";
    private static final String VERTICAL_BAR = "|";
    private static final String DOT = ".";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(List<Racer> racers) {
        StringBuilder result = new StringBuilder();
        String format = "%s. %s|%s|%s";
        int dividingLineIndex = 15;
        for (int i = 0; i < racers.size(); i++) {
            if (i == dividingLineIndex) {
                int lineLength = result.length() / dividingLineIndex - 1;
                result.append(String.join("", Collections.nCopies(lineLength, HYPHEN)));
                result.append(NEW_LINE);
            }
            String formattedName = formatName(racers, i);
            String formattedCar = formatCar(racers, i);
            String formattedTime = formatTime(racers, i);
            result.append(String.format(format, Integer.toString(i + 1), formattedName, formattedCar, formattedTime));
        }
        return result.toString();
    }

    private String formatName(List<Racer> racers, int index) {
        String name = racers.get(index).getName();
        List<String> names = racers.stream().map(Racer::getName).collect(Collectors.toList());
        int nameRetreat = names.stream().mapToInt(String::length).max().orElse(0);
        int nameLength = racers.get(index).getName().length();
        int numberLength =  Integer.toString(index + 1).length() - 1;
        String result;
        int width = nameRetreat - nameLength - numberLength;
        if (width > 0) {
            String format = "%-" + width + "s";
            result = String.format("%s%s", name, String.format(format, ""));
        } else {
            result = name;
        }
        return result;
    }

    private String formatCar(List<Racer> racers, int index) {
        String car = racers.get(index).getCar();
        List<String> cars = racers.stream().map(Racer::getCar).collect(Collectors.toList());
        int carRetreat = cars.stream().collect(Collectors.summarizingInt(String::length)).getMax();
        int carLenght = racers.get(index).getCar().length();
        String result;
        int width = carRetreat - carLenght;
        if (width > 0) {
            String format = "%-" + width + "s";
            result = String.format("%s%s", car, String.format(format, ""));
        } else {
            result = car;
        }
        return result;
    }

    private String formatTime(List<Racer> racers, int index) {
        Duration duration = racers.get(index).getLapTime();
        return String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60,
                duration.toMillis() % 1000) + NEW_LINE;
    }
}
