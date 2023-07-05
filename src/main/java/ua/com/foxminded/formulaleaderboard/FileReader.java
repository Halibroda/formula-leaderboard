package ua.com.foxminded.formulaleaderboard;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class FileReader {

    public Stream<String> readUsingStream(String filePath) throws IOException {
        try {
            return Files.lines(Paths.get(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }
}
