package ua.com.foxminded.formulaleaderboard;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class RacersLeaderboardFormatterTest {

    private RacersLeaderboardFormatter formatter = new RacersLeaderboardFormatter();

    @Test
    void format_ThreeRacers_correctLine() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("LKN", "Liade Kased", "Nano Super fast car", Duration.ofMinutes(10)));
        racers.add(new Racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", Duration.ofMinutes(11)));
        racers.add(new Racer("KRF", "Kimi Raikkonen", "FERRARI", Duration.ofMinutes(12)));

        StringBuilder expected = new StringBuilder();
        expected.append("1. Liade Kased     |Nano Super fast car      |10:00.00" + System.lineSeparator());
        expected.append("2. Daniel Ricciardo|RED BULL RACING TAG HEUER|11:00.00" + System.lineSeparator());
        expected.append("-------------------------------------------------------" + System.lineSeparator());
        expected.append("3. Kimi Raikkonen  |FERRARI                  |12:00.00" + System.lineSeparator());
        assertEquals(expected.toString(), formatter.format(racers, 2));
    }

    @Test
    void format_noRacers_emptyLine() {
        List<Racer> racers = new ArrayList<>();
        StringBuilder expected = new StringBuilder();
        assertEquals(expected.toString(), formatter.format(racers));
    }

    @Test
    void format_singleLatterRacers_correctLine() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("L", "L", "N", Duration.ofMinutes(10)));
        racers.add(new Racer("D", "D", "R", Duration.ofMinutes(11)));
        racers.add(new Racer("K", "K", "F", Duration.ofMinutes(12)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(13)));
        racers.add(new Racer("D", "D", "D", Duration.ofMinutes(14)));
        racers.add(new Racer("F", "F", "A", Duration.ofMinutes(15)));
        racers.add(new Racer("B", "G", "G", Duration.ofMinutes(16)));

        StringBuilder expected = new StringBuilder();
        expected.append("1. L|N|10:00.00" + System.lineSeparator());
        expected.append("2. D|R|11:00.00" + System.lineSeparator());
        expected.append("3. K|F|12:00.00" + System.lineSeparator());
        expected.append("4. A|A|13:00.00" + System.lineSeparator());
        expected.append("5. D|D|14:00.00" + System.lineSeparator());
        expected.append("6. F|A|15:00.00" + System.lineSeparator());
        expected.append("7. G|G|16:00.00" + System.lineSeparator());
        assertEquals(expected.toString(), formatter.format(racers));
    }

    @Test
    void format_manyRacers_correctLine() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));
        racers.add(new Racer("A", "A", "A", Duration.ofMinutes(10)));

        StringBuilder expected = new StringBuilder();
        expected.append("1 . A|A|10:00.00" + System.lineSeparator());
        expected.append("2 . A|A|10:00.00" + System.lineSeparator());
        expected.append("3 . A|A|10:00.00" + System.lineSeparator());
        expected.append("4 . A|A|10:00.00" + System.lineSeparator());
        expected.append("5 . A|A|10:00.00" + System.lineSeparator());
        expected.append("6 . A|A|10:00.00" + System.lineSeparator());
        expected.append("7 . A|A|10:00.00" + System.lineSeparator());
        expected.append("8 . A|A|10:00.00" + System.lineSeparator());
        expected.append("9 . A|A|10:00.00" + System.lineSeparator());
        expected.append("10. A|A|10:00.00" + System.lineSeparator());
        expected.append("11. A|A|10:00.00" + System.lineSeparator());
        expected.append("12. A|A|10:00.00" + System.lineSeparator());
        expected.append("13. A|A|10:00.00" + System.lineSeparator());
        expected.append("14. A|A|10:00.00" + System.lineSeparator());
        expected.append("15. A|A|10:00.00" + System.lineSeparator());
        expected.append("-----------------" + System.lineSeparator());
        expected.append("16. A|A|10:00.00" + System.lineSeparator());
        expected.append("17. A|A|10:00.00" + System.lineSeparator());
        expected.append("18. A|A|10:00.00" + System.lineSeparator());
        expected.append("19. A|A|10:00.00" + System.lineSeparator());
        expected.append("20. A|A|10:00.00" + System.lineSeparator());
        expected.append("21. A|A|10:00.00" + System.lineSeparator());
        expected.append("22. A|A|10:00.00" + System.lineSeparator());
        expected.append("23. A|A|10:00.00" + System.lineSeparator());
        expected.append("24. A|A|10:00.00" + System.lineSeparator());
        expected.append("25. A|A|10:00.00" + System.lineSeparator());
        expected.append("26. A|A|10:00.00" + System.lineSeparator());
        expected.append("27. A|A|10:00.00" + System.lineSeparator());
        expected.append("28. A|A|10:00.00" + System.lineSeparator());
        expected.append("29. A|A|10:00.00" + System.lineSeparator());
        expected.append("30. A|A|10:00.00" + System.lineSeparator());
        assertEquals(expected.toString(), formatter.format(racers));
    }

    @Test
    void getMaxPropertyLength_someRacersNames_maxLengthOfRacerNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)));
        int result = formatter.getMaxPropertyLength(racers,
                r -> r.getName().length() + Integer.toString(racers.indexOf(r) + 1).length() - 1);
        assertEquals(5, result);
    }

    @Test
    void getMaxPropertyLength_singleLetterRacersNames_maxLengthOfRacerNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "A", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "B", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "C", "Car3", Duration.ofSeconds(620)));
        int result = getMaxPropertyLength(racers,
                r -> r.getName().length() + Integer.toString(racers.indexOf(r) + 1).length() - 1);
        Assertions.assertEquals(1, result);
    }

    @Test
    void getMaxPropertyLength_someRacersCars_maxLengthOfCarNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "Car1", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "Car2", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "Car3", Duration.ofSeconds(620)));
        int result = getMaxPropertyLength(racers, r -> r.getCar().length());
        Assertions.assertEquals(4, result);
    }

    @Test
    void getMaxPropertyLength_singleLetterRacersCars_maxLengthOfCarNames() {
        List<Racer> racers = new ArrayList<>();
        racers.add(new Racer("R1", "John", "F", Duration.ofSeconds(330)));
        racers.add(new Racer("R2", "Mike", "P", Duration.ofSeconds(225)));
        racers.add(new Racer("R3", "Alice", "M", Duration.ofSeconds(620)));
        int result = getMaxPropertyLength(racers, r -> r.getCar().length());
        Assertions.assertEquals(1, result);
    }
}
