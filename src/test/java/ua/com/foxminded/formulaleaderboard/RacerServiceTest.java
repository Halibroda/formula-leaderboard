package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class RacerServiceTest {

    @Mock
    private FileReader reader;

    @InjectMocks
    private RacerService racerService;

    @Test
    void getRacers_someRacers_sortedListOfRacers() throws FileNotFoundException {
        String startFilePath = "startFile.txt";
        String endFilePath = "endFile.txt";
        String abbreviationsFilePath = "abbreviationsFile.txt";
        Stream<String> startTime = Stream.of("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:01:58.917",
                "BVF2018-05-24_12:00:58.917");
        Stream<String> endTime = Stream.of("SVF2018-05-24_12:02:58.917", "AVF2018-05-24_12:02:58.917",
                "BVF2018-05-24_12:02:58.917");
        Stream<String> abbreviations = Stream.of("SVF_Sebastian Vettel_FERRARI", "AVF_Aebastian Vettel_FARRARI",
                "BVF_Bebastian Vettel_FERRARB");
        when(reader.readAsStream(startFilePath)).thenReturn(startTime);
        when(reader.readAsStream(endFilePath)).thenReturn(endTime);
        when(reader.readAsStream(abbreviationsFilePath)).thenReturn(abbreviations);

        List<Racer> racers = racerService.getRacers(startFilePath, endFilePath, abbreviationsFilePath);

        List<Racer> expectedRacers = new ArrayList<>();
        expectedRacers.add(new Racer("SVF", "Sebastian Vettel", "FERRARI", Duration.parse("PT0S")));
        expectedRacers.add(new Racer("AVF", "Aebastian Vettel", "FARRARI", Duration.parse("PT1M")));
        expectedRacers.add(new Racer("BVF", "Bebastian Vettel", "FERRARB", Duration.parse("PT2M")));
        assertEquals(expectedRacers, racers);
    }

    @Test
    void getRacers_emptyFile_emptyList() throws FileNotFoundException {
        List<Racer> result = racerService.getRacers("RacerServiceEmptyTest.txt", "RacerServiceEmptyTest.txt",
                "RacerServiceEmptyTest.txt");
        assertEquals(new ArrayList<Racer>(), result);
    }
}
