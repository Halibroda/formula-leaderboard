package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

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
    void getRacers_someRacers_sortedListOfRacers() throws FileNotFoundException {
        MockitoAnnotations.openMocks(this);
        String startFilePath = "startFile.txt";
        String endFilePath = "endFile.txt";
        String abbreviationsFilePath = "abbreviationsFile.txt";
        Stream<String> startTime = Arrays
                .asList("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:01:58.917", "BVF2018-05-24_12:00:58.917")
                .stream();
        Stream<String> endTime = Arrays
                .asList("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:02:58.917", "BVF2018-05-24_12:02:58.917")
                .stream();
        Stream<String> abbreviations = Arrays
                .asList("SVF_Sebastian Vettel_FERRARI", "AVF_Aebastian Vettel_FARRARI", "BVF_Bebastian Vettel_FERRARB")
                .stream();
        when(reader.readAsStream(startFilePath)).thenReturn(startTime);
        when(reader.readAsStream(endFilePath)).thenReturn(endTime);
        when(reader.readAsStream(abbreviationsFilePath)).thenReturn(abbreviations);

        List<Racer> racers = racerService.getRacers(startFilePath, endFilePath, abbreviationsFilePath);

        List<Racer> expectedRacers = new ArrayList<>();
        expectedRacers.add(new Racer("AVF", "Aebastian Vettel", "FARRARI", Duration.parse("PT1M")));
        expectedRacers.add(new Racer("SVF", "Sebastian Vettel", "FERRARI", Duration.parse("PT0S")));
        expectedRacers.add(new Racer("BVF", "Bebastian Vettel", "FERRARB", Duration.parse("PT2M")));
        assertEquals(3, racers.size());
        assertEquals(true, expectedRacers.equals(racers));
    }

    @Test
    void getRacers_noFiles_throwException() throws FileNotFoundException {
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
