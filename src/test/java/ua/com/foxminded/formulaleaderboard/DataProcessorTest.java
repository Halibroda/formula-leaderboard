package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DataProcessorTest {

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
    void composeData_mapsOfRacersAndLapTime_correctListOfRacers() {
        Map<String, Duration> lapDuration = new HashMap<>();
        lapDuration.put("R1", Duration.ofSeconds(330));
        lapDuration.put("R2", Duration.ofSeconds(225));
        lapDuration.put("R3", Duration.ofSeconds(620));
        Map<String, List<String>> racerNameCar = new HashMap<>();
        racerNameCar.put("R1", Arrays.asList("John", "Car1"));
        racerNameCar.put("R2", Arrays.asList("Mike", "Car2"));
        racerNameCar.put("R3", Arrays.asList("Alice", "Car3"));
        List<Racer> result = DataProcessor.composeData(lapDuration, racerNameCar);
        Assertions.assertEquals(3, result.size());
        Assertions.assertEquals(true, (new Racer("R1", "John", "Car1", Duration.ofSeconds(330))).equals(result.get(2)));
        Assertions.assertEquals(true, (new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225))).equals(result.get(0)));
        Assertions.assertEquals(true,
                (new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620))).equals(result.get(1)));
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

    @Test
    void getMaxNameLength_someRacersNames_maxLengthOfRacerNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)));
        int result = DataProcessor.getMaxNameLength(racers);
        Assertions.assertEquals(5, result);
    }

    @Test
    void getMaxNameLength_singleLetterRacersNames_maxLengthOfRacerNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "A", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "B", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "C", "Car3", Duration.ofSeconds(620)));
        int result = DataProcessor.getMaxNameLength(racers);
        Assertions.assertEquals(1, result);
    }

    @Test
    void getMaxCarLength_someRacersCars_maxLengthOfCarNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)));
        int result = DataProcessor.getMaxCarLength(racers);
        Assertions.assertEquals(4, result);
    }

    @Test
    void getMaxCarLength_singleLetterRacersCars_maxLengthOfCarNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "F", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "P", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "M", Duration.ofSeconds(620)));
        int result = DataProcessor.getMaxCarLength(racers);
        Assertions.assertEquals(1, result);
    }
}
