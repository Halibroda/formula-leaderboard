package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class DataFormatter {

    private static final String WHITESPACE = " ";
    private static final String HYPHEN_LINE = "-------------------------------------------------------";
    private static final String VERTICAL_BAR = "|";
    private static final String DOT = ".";
    private static final String NEW_LINE = System.lineSeparator();

    public String format(List<Racer> racers) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < racers.size(); i++) {
            if (i == 15) {
                result.append(HYPHEN_LINE + NEW_LINE);
            }
            result.append(formatNumber(i));
            result.append(formatName(racers, i));
            result.append(formatCar(racers, i));
            result.append(formatTime(racers, i));
        }
        return result.toString();
    }

    private String formatNumber(int index) {
        return Integer.toString(index + 1) + DOT + WHITESPACE;
    }

    private String formatName(List<Racer> racers, int index) {
        StringBuilder result = new StringBuilder(racers.get(index).getName());
        List<String> names = racers.stream().map(Racer::getName).collect(Collectors.toList());
        int nameRetreat = names.stream().collect(Collectors.summarizingInt(String::length)).getMax();
        int nameLenght = racers.get(index).getName().length();
        int numberLenght =  Integer.toString(index + 1).length() - 1;
        for (int j = 0; j < nameRetreat - nameLenght - numberLenght; j++) {
            result.append(WHITESPACE);
        }
        result.append(VERTICAL_BAR);
        return result.toString();
    }

    private String formatCar(List<Racer> racers, int index) {
        StringBuilder result = new StringBuilder(racers.get(index).getCar());
        List<String> cars = racers.stream().map(Racer::getCar).collect(Collectors.toList());
        int carRetreat = cars.stream().collect(Collectors.summarizingInt(String::length)).getMax();
        int carLenght = racers.get(index).getCar().length();
        for (int j = 0; j < carRetreat - carLenght; j++) {
            result.append(WHITESPACE);
        }
        result.append(VERTICAL_BAR);
        return result.toString();
    }

    private String formatTime(List<Racer> racers, int index) {
        Duration duration = racers.get(index).getLapTime();
        return String.format("%02d:%02d.%02d", duration.toMinutes() % 60, duration.getSeconds() % 60,
                duration.toMillis() % 1000) + NEW_LINE;
    }
}
