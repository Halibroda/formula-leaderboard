package ua.com.foxminded.formulaleaderboard;

import static ua.com.foxminded.formulaleaderboard.DataFormatter.format;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.calculateTime;
import static ua.com.foxminded.formulaleaderboard.DataProcessor.sortLapTime;
import static ua.com.foxminded.formulaleaderboard.DataReader.readFile;

import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        try {
            Map<String, Duration> lapDuration = calculateTime(readFile("src/main/resources/start.log"), readFile("src/main/resources/end.log"));
            Map<String, List<String>> racers = readFile("src/main/resources/abbreviations.txt");
            List<String> sortedRasers = sortLapTime(lapDuration);
            String result = format(sortedRasers, lapDuration, racers);
            System.out.println(result);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
