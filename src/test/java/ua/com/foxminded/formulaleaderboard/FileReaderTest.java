package ua.com.foxminded.formulaleaderboard;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FileReaderTest {

    FileReader fileReader = new FileReader();
    
    @Test
    void readUsingStream_threeLineFile_correctStream() throws IOException {
        String fileName = "testFile.txt";
        Stream<String> actual = fileReader.readAsStream(fileName);
        Assertions.assertNotNull(actual);
        List<String> expectedLines = Arrays.asList("Line 1", "Line 2", "Line 3");
        assertThat(actual).containsExactlyElementsOf(expectedLines);
    }

    @Test
    void readUsingStream_nonExistentFile_errorMassage() {
        String fileName = "nonexistentFile.txt";
        Assertions.assertThrows(FileNotFoundException.class, () -> fileReader.readAsStream(fileName));
    }
}
