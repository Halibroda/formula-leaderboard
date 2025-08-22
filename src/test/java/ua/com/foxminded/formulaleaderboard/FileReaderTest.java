package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.*;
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
    void readAsStream_threeLineFile_correctStream() throws IOException {
        String fileName = "testFile.txt";

        Stream<String> actual = fileReader.readAsStream(fileName);

        List<String> expectedLines = Arrays.asList("Line 1", "Line 2", "Line 3");
        assertThat(actual).containsExactlyElementsOf(expectedLines);
    }

    @Test
    void readAsStream_nonExistentFile_errorMassage() {
        String fileName = "nonexistentFile.txt";

        FileNotFoundException exception = Assertions.assertThrows(FileNotFoundException.class,
                () -> fileReader.readAsStream(fileName));

        String expectedErrorMessage = fileName + " is not found";
        String actualErrorMessage = exception.getMessage();
        assertEquals(expectedErrorMessage, actualErrorMessage);
    }
}
