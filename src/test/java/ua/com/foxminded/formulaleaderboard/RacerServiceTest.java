package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

class RacerServiceTest {

    @Mock
    private FileReader reader;

    @InjectMocks
    private RacerService racerService;

    // TODO rename tests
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

    // TODO rework tests
    @Test
    void calculateTime_differenceInMinutes_correctDifference() {
        Map<String, List<String>> startTime = new HashMap<>();
        startTime.put("A", Arrays.asList("someValue", "10:00:00"));
        startTime.put("B", Arrays.asList("someValue", "11:00:00"));
        startTime.put("C", Arrays.asList("someValue", "00:00:00"));
        startTime.put("D", Arrays.asList("someValue", "20:50:00"));
        Map<String, List<String>> endTime = new HashMap<>();
        endTime.put("A", Arrays.asList("someValue", "10:01:00"));
        endTime.put("B", Arrays.asList("someValue", "11:59:00"));
        endTime.put("C", Arrays.asList("someValue", "00:00:00"));
        endTime.put("D", Arrays.asList("someValue", "21:40:00"));
        Map<String, Duration> result = DataProcessor.calculateTime(startTime, endTime);
        Assertions.assertEquals(Duration.ofMinutes(1), result.get("A"));
        Assertions.assertEquals(Duration.ofMinutes(59), result.get("B"));
        Assertions.assertEquals(Duration.ofMinutes(0), result.get("C"));
        Assertions.assertEquals(Duration.ofMinutes(50), result.get("D"));
    }

    @Test
    void calculateTime_differenceInSeconds_correctDifference() {
        Map<String, List<String>> startTime = new HashMap<>();
        startTime.put("A", Arrays.asList("someValue", "10:00:10"));
        startTime.put("B", Arrays.asList("someValue", "10:00:11"));
        startTime.put("C", Arrays.asList("someValue", "10:00:12"));
        startTime.put("D", Arrays.asList("someValue", "10:00:13"));
        Map<String, List<String>> endTime = new HashMap<>();
        endTime.put("A", Arrays.asList("someValue", "10:00:10"));
        endTime.put("B", Arrays.asList("someValue", "10:00:12"));
        endTime.put("C", Arrays.asList("someValue", "10:00:21"));
        endTime.put("D", Arrays.asList("someValue", "10:01:14"));
        Map<String, Duration> result = DataProcessor.calculateTime(startTime, endTime);
        Assertions.assertEquals(Duration.ofSeconds(0), result.get("A"));
        Assertions.assertEquals(Duration.ofSeconds(1), result.get("B"));
        Assertions.assertEquals(Duration.ofSeconds(9), result.get("C"));
        Assertions.assertEquals(Duration.ofSeconds(61), result.get("D"));
    }

    @Test
    void calculateTime_differenceInMillis_correctDifference() {
        Map<String, List<String>> startTime = new HashMap<>();
        startTime.put("A", Arrays.asList("someValue", "10:10:00.00"));
        startTime.put("B", Arrays.asList("someValue", "10:10:00.00"));
        startTime.put("C", Arrays.asList("someValue", "10:10:00.00"));
        startTime.put("D", Arrays.asList("someValue", "10:10:00.999"));
        Map<String, List<String>> endTime = new HashMap<>();
        endTime.put("A", Arrays.asList("someValue", "10:10:00.00"));
        endTime.put("B", Arrays.asList("someValue", "10:10:00.10"));
        endTime.put("C", Arrays.asList("someValue", "10:10:00.100"));
        endTime.put("D", Arrays.asList("someValue", "10:10:01.299"));
        Map<String, Duration> result = DataProcessor.calculateTime(startTime, endTime);
        Assertions.assertEquals(Duration.ofMillis(0), result.get("A"));
        Assertions.assertEquals(Duration.ofMillis(100), result.get("B"));
        Assertions.assertEquals(Duration.ofMillis(100), result.get("C"));
        Assertions.assertEquals(Duration.ofMillis(300), result.get("D"));
    }

    @Test
    void normalizeData_simpleArray_correctList() {
        List<String> data = new ArrayList<>();
        data.add("Rc1_ABC_DEF");
        data.add("Rc2_XYZ");
        Map<String, List<String>> result = DataProcessor.normalizeData(data);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(Arrays.asList("ABC", "DEF"), result.get("Rc1"));
        Assertions.assertEquals(Arrays.asList("XYZ"), result.get("Rc2"));
    }

    @Test
    void sortRacersByLapTime_listOfRacers_racersSortedByLapTime() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)));
        List<Racer> result = DataProcessor.sortRacersByLapTime(racers);
        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)), result.get(0));
        Assertions.assertEquals(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)), result.get(1));
        Assertions.assertEquals(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)), result.get(2));
    }
}
