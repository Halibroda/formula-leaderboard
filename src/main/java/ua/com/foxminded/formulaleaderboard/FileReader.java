package ua.com.foxminded.formulaleaderboard;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.stream.Stream;

public class FileReader {

    public Stream<String> readUsingStream(String fileName) {
        InputStream ioStream = this.getClass().getClassLoader().getResourceAsStream(fileName);
        if (ioStream == null) {
            throw new IllegalArgumentException(fileName + " is not found");
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(ioStream));
        return reader.lines();
    }
}
