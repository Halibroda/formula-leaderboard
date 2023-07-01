package ua.com.foxminded.formulaleaderboard;

import java.time.Duration;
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
    
}
