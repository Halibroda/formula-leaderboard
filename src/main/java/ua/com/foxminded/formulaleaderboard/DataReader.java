package ua.com.foxminded.formulaleaderboard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataReader {

    private DataReader() {
        throw new IllegalStateException("Utility class");
    }

    public static Map<String, List<String>> readUsingStream(String filePath) throws IOException {
        Map<String, List<String>> data = new HashMap<>();
        List<String> list = new ArrayList<>();
        try (Stream<String> stream = Files.lines(Paths.get(filePath))) {
            list = stream.collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (String line : list) {
            List<String> lineData = new ArrayList<>();
            String abbreviation = line.substring(0, 3);
            line = line.substring(3);
            String[] splitedLine = line.split("_");
            for (String word : splitedLine) {
                if (!"".equals(word)) {
                    lineData.add(word);
                }
            }
            data.put(abbreviation, lineData);
        }
        return data;
    }
}
