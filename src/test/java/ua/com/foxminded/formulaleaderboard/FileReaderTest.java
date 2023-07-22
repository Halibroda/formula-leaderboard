package ua.com.foxminded.formulaleaderboard;

import java.io.IOException;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FileReaderTest {

    FileReader fileReader = new FileReader();
    
    @Test
    void readUsingStream_threeLineFile_correctStream() throws IOException {
        String fileName = "testFile.txt";
        Stream<String> lines = fileReader.readAsStream(fileName);
        Assertions.assertNotNull(lines);
        String[] expectedLines = { "Line 1", "Line 2", "Line 3" };
        Assertions.assertArrayEquals(expectedLines, lines.toArray());
    }

    @Test
    void readUsingStream_nonExistentFile_errorMassage() {
        String fileName = "nonexistentFile.txt";
        Assertions.assertThrows(IllegalArgumentException.class, () -> fileReader.readAsStream(fileName));
    }
}
