package ua.com.foxminded.formulaleaderboard;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class FileReaderTest {

    @Test
    void readUsingStream_threeLineFile_correctStream() throws IOException {
        String filePath = "src/test/resources/testfile.txt";
        String content = "Line 1\nLine 2\nLine 3";
        Files.write(Paths.get(filePath), content.getBytes());
        FileReader reader = new FileReader();
        Stream<String> stream = null;
        try {
            stream = reader.readUsingStream(filePath);
            Assertions.assertNotNull(stream);
            Assertions.assertEquals(3, stream.count());
        } finally {
            if (stream != null) {
                stream.close();
            }
            Files.deleteIfExists(Paths.get(filePath));
        }
    }

    @Test
    void readUsingStream_nonExistentFile_errorMassage() {
        String filePath = "src" + File.separator + "test" + File.separator + "resources" + File.separator
                + "nonexistentfile.txt";
        FileReader reader = new FileReader();
        Throwable exception = Assertions.assertThrows(IOException.class, () -> {
            reader.readUsingStream(filePath);
        });
        Assertions.assertEquals(NoSuchFileException.class, exception.getClass());
        Assertions.assertEquals(filePath, exception.getMessage());
    }
}
