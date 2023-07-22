package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class RacerServiceTest {

    @Mock
    private FileReader reader;

    @InjectMocks
    private RacerService racerService;

    @Test
    void testGetRacers() throws FileNotFoundException {
        MockitoAnnotations.openMocks(this);
        String startFilePath = "startFile.txt";
        String endFilePath = "endFile.txt";
        String abbreviationsFilePath = "abbreviationsFile.txt";
        List<String> startTime = Arrays.asList("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:01:58.917",
                "BVF2018-05-24_12:00:58.917");
        List<String> endTime = Arrays.asList("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:02:58.917",
                "BVF2018-05-24_12:02:58.917");
        List<String> abbreviations = Arrays.asList("SVF_Sebastian Vettel_FERRARI", "AVF_Aebastian Vettel_FARRARI",
                "BVF_Bebastian Vettel_FERRARB");
        when(reader.readAsStream(startFilePath)).thenReturn(startTime.stream());
        when(reader.readAsStream(endFilePath)).thenReturn(endTime.stream());
        when(reader.readAsStream(abbreviationsFilePath)).thenReturn(abbreviations.stream());
        List<Racer> racers = racerService.getRacers(startFilePath, endFilePath, abbreviationsFilePath);
        assertEquals(3, racers.size());
    }

    @Test
    void testGetRacersWithInvalidFile() throws FileNotFoundException {
        MockitoAnnotations.openMocks(this);
        String startFilePath = "nonexistentStartFile.txt";
        String endFilePath = "nonexistentEndFile.txt";
        String abbreviationsFilePath = "nonexistentAbbreviationsFile.txt";
        when(reader.readAsStream(startFilePath)).thenThrow(new IllegalArgumentException());
        when(reader.readAsStream(endFilePath)).thenReturn(Arrays.stream(new String[] {}));
        when(reader.readAsStream(abbreviationsFilePath)).thenReturn(Arrays.stream(new String[] {}));
        assertThrows(IllegalArgumentException.class,
                () -> racerService.getRacers(startFilePath, endFilePath, abbreviationsFilePath));
    }
}
