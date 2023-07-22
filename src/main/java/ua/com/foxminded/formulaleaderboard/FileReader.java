package ua.com.foxminded.formulaleaderboard;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Stream;

public class FileReader {

    public Stream<String> readAsStream(String fileName) throws FileNotFoundException {
        InputStream fileStream = this.getClass().getClassLoader().getResourceAsStream(fileName);
        if (fileStream == null) {
            throw new FileNotFoundException(fileName + " is not found");
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(fileStream));
        return reader.lines();
    }
}
